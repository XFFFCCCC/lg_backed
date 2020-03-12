package com.pcl.healthism.bussiness.wxmp.common.service.state;

import com.google.common.base.Strings;
import com.pcl.healthism.bussiness.common.tools.JsonTool;
import com.pcl.healthism.bussiness.common.tools.LanguageTool;
import com.pcl.healthism.bussiness.common.tools.NumberTool;
import com.pcl.healthism.bussiness.emotion.chat.WxEmotionMessageService;
import com.pcl.healthism.bussiness.emotion.question.EQuestion;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUser;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUserState;
import com.pcl.healthism.bussiness.wxmp.common.service.StateHandler;
import com.pcl.healthism.bussiness.wxmp.common.service.session.WxSession;
import com.pcl.healthism.dao.mapper.EmotionLogMapper;
import com.pcl.healthism.dao.po.EmotionRecordLogPO;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import me.chanjar.weixin.common.api.WxConsts;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutMessage;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class EmotionStateHandler implements StateHandler {
    private final WxEmotionMessageService wxEmotionMessageService;
    private final WxMpService wxMpService;
    private final EmotionLogMapper emotionLogMapper;

    @Override
    public WxUserState type() {
        return WxUserState.EMOTION;
    }

    @Override
    public WxMpXmlOutMessage handler(WxMpXmlMessage message, WxSession session) {
//        if (message.getMsgType().equals(WxConsts.XmlMsgType.TEXT)) {
//            return wxEmotionMessageService.processText(message, wxMpService, session);
//        } else if (message.getMsgType().equals(WxConsts.XmlMsgType.VOICE)) {
//            return wxEmotionMessageService.processVoice(message, wxMpService);
//        }
//        return null;
        return processRecordEmotion(message, session);
    }

    @Override
    public WxMpXmlOutMessage handleButton(WxMpXmlMessage message, WxSession session) {
        EmotionData data = null;
        State state = null;
        if (Strings.isNullOrEmpty(session.getSessionData())) {
            data = new EmotionData();
            data.setState(State.INIT.getCode());
            session.changeData(JsonTool.serialize(data)).save();
            state = State.INIT;
        } else {
            data = JsonTool.parse(session.getSessionData(), EmotionData.class);
            state = State.from(data.getState());
        }
        return buildMessage(message, state.render(data, false));
    }

    private WxMpXmlOutMessage processRecordEmotion(WxMpXmlMessage message, WxSession session) {
        String content = message.getContent();
        if (message.getMsgType().equals(WxConsts.XmlMsgType.VOICE)) {
            content = message.getRecognition();
        }
        EmotionData data = JsonTool.parse(session.getSessionData(), EmotionData.class);
        State state = State.from(data.getState());
        if (LanguageTool.isGoBack(content)) {
            return processGoBack(message, session, data, state);
        }
        switch (state){
            case INIT:
                if (!message.getMsgType().equals(WxConsts.XmlMsgType.VOICE)) {
                    return buildMessage(message, state.render(data, true));
                }
                String path = wxEmotionMessageService.processVoice(message);
                state = state.next();
                data.setVoiceUrl(path);
                data.setState(state.code);
                session.changeData(JsonTool.serialize(data)).save();
                return buildMessage(message, state.render(data, false));
            case VOICE:
                int eOp = getNumber(content);
                if (!EQuestion.Emotion.okOption(eOp)) {
                    return buildMessage(message, state.render(data, true));
                }
                state = state.next();
                data.setState(state.code);
                data.setEmotionOp(eOp);
                session.changeData(JsonTool.serialize(data)).save();
                return buildMessage(message, state.render(data, false));
            case EMOTION:
                int vOp = getNumber(content);
                if (!EQuestion.Valence.okOption(vOp)) {
                    return buildMessage(message, state.render(data, true));
                }
                state = state.next();
                data.setState(state.code);
                data.setValenceOp(vOp);
                session.changeData(JsonTool.serialize(data)).save();
                return buildMessage(message, state.render(data, false));
            case VALENCE:
                int aOp = getNumber(content);
                if (!EQuestion.Arousal.okOption(aOp)) {
                    return buildMessage(message, state.render(data, true));
                }
                state = state.next();
                data.setState(state.code);
                data.setArousalOp(aOp);
                session.changeData(JsonTool.serialize(data)).save();
                return buildMessage(message, state.render(data, false));
            case AROUSAL:
                if (LanguageTool.isYes(content)) {
                    state = state.next();
                    saveNewEmotionLog(session, data);
                    session.change(WxUserState.INIT, "").save();
                    return buildMessage(message, state.render(data, false));
                }
                return buildMessage(message, state.render(data, true));
        }
        return null;
    }


    private void saveNewEmotionLog(WxSession session, EmotionData data) {
        EmotionRecordLogPO record = new EmotionRecordLogPO();
        WxUser user = session.getUser();
        record.setTimestamp(System.currentTimeMillis());
        record.setUserId(user.getOpenId());
        record.setMessageId(0);
        record.setUserMobile(user.getUserMobile());
        record.setLatitude(session.getLatitude());
        record.setLongitude(session.getLongitude());
        record.setUrl(data.getVoiceUrl());
        record.setEmotion("default");
        record.setValence("default");
        record.setArousal("default");
        record.setQ1(EQuestion.Emotion.from(data.getEmotionOp()).getDesc());
        record.setQ2(EQuestion.Valence.from(data.getValenceOp()).getDesc());
        record.setQ3(EQuestion.Arousal.from(data.getArousalOp()).getDesc());
        record.setStatus("1");
        emotionLogMapper.insert(record);
    }

    private int getNumber(String content) {
        content = LanguageTool.removeUselessChars(content);
        content = content.replace("第", "");
        return NumberTool.getIntegerFromLiteral(content);
    }


    private WxMpXmlOutMessage processGoBack(WxMpXmlMessage message, WxSession session, EmotionData data, State state) {
        if (state == State.INIT) {
            session.change(WxUserState.INIT, "").save();
            return buildMessage( message,defaultTips());
        }
        state = state.prev();
        data.setState(state.code);
        session.changeData(JsonTool.serialize(data)).save();
        return buildMessage(message, state.render(data, false));
    }

    private enum  State {
        INIT(1){
            @Override
            String render(EmotionData data, boolean isError) {
                if (isError) {
                    return "请录入语音!";
                }
                return "请用一段语音来描述下您的心境状态，可随意说说任何内容。您可以随时语音或文字输入【回退】，回到上一步操作，或【取消】退出记录流程";
            }
        },
        VOICE(3) {
            @Override
            String render(EmotionData data, boolean isError) {
                if (isError) {
                    return  EQuestion.Emotion.errorTips();
                }
                return "系统已记录语音。" + EQuestion.Emotion.tips();
            }
        },
        EMOTION(5){
            @Override
            String render(EmotionData data, boolean isError) {
                if (isError) {
                    return EQuestion.Valence.errorTips();
                }
                return  String.format("您的情绪选项是【%d】。)", data.emotionOp) + EQuestion.Valence.tips();
            }
        },
        VALENCE(10){
            @Override
            String render(EmotionData data, boolean isError) {
                if (isError) {
                    return EQuestion.Arousal.errorTips();
                }
                return String.format("您的愉悦度选项是【%d】。)", data.valenceOp) + EQuestion.Arousal.tips();
            }
        },
        AROUSAL(15){
            @Override
            String render(EmotionData data, boolean isError) {
                return "本次已输入的情绪记录是【" + buildEmotionExp(data) +
                        "】,请输入【确认】来提交本次记录，或者输入【取消】放弃本次记录";
            }
        },
        END(99){
            @Override
            String render(EmotionData data, boolean isError) {
                return "记录已提交";
            }
        };
        private int code;

        State(int code) {
            this.code = code;
        }

        private static Map<Integer, State> enumMap;
        private static List<State> states;
        static {
            enumMap = Stream.of(values()).collect(Collectors.toMap(l -> l.code, l -> l));
            states = Arrays.asList(values());
        }

        public static State from(int code) {
            return enumMap.getOrDefault(code, INIT);
        }

        abstract String render(EmotionData data, boolean isError);

        private State prev() {
            if (this == INIT) {
                return this;
            }
            int idx = states.indexOf(this);
            return states.get(idx - 1);
        }

        private State next() {
            int idx = states.indexOf(this);
            if (idx  != states.size() - 1) {
                ++idx;
            }
            return states.get(idx);
        }

        public int getCode() {
            return code;
        }
    }

    private static String buildEmotionExp(EmotionData data) {
        EQuestion.Emotion emotion = EQuestion.Emotion.from(data.getEmotionOp());
        EQuestion.Valence valence = EQuestion.Valence.from(data.getValenceOp());
        EQuestion.Arousal arousal = EQuestion.Arousal.from(data.getArousalOp());
        return String.format("%s、%s、%s",emotion.getDesc(), valence.getDesc(), arousal.getDesc());
    }

    @Data
    private static class EmotionData {
        private int state;
        private String voiceUrl;
        private int emotionOp;
        private int valenceOp;
        private int arousalOp;
    }
}
