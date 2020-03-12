package com.pcl.healthism.bussiness.wxmp.common.service.state;

import com.google.common.base.Strings;
import com.pcl.healthism.bussiness.common.tools.JsonTool;
import com.pcl.healthism.bussiness.common.tools.LanguageTool;
import com.pcl.healthism.bussiness.common.tools.NumberTool;
import com.pcl.healthism.bussiness.common.tools.WeightTool;
import com.pcl.healthism.bussiness.food.FoodImageService;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUser;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUserState;
import com.pcl.healthism.bussiness.wxmp.common.service.StateHandler;
import com.pcl.healthism.bussiness.wxmp.common.service.WxUserService;
import com.pcl.healthism.bussiness.wxmp.common.service.session.WxSession;
import com.pcl.healthism.dao.mapper.FoodEatenLogMapper;
import com.pcl.healthism.dao.po.FoodEatenLogPO;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.api.WxConsts;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutMessage;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;


@Service
@Slf4j
@RequiredArgsConstructor
public class FoodStateHandler implements StateHandler {
    private final FoodEatenLogMapper eatenLogMapper;
    private final WxUserService wxUserService;
    private final FoodImageService foodImageService;

    @Override
    public WxUserState type() {
        return WxUserState.FOOD;
    }

    @Override
    public WxMpXmlOutMessage handler(WxMpXmlMessage message, WxSession session) {
        if (message.getMsgType().equals(WxConsts.XmlMsgType.IMAGE)) {
            return null;
        }
        String content = message.getContent();
        if (message.getMsgType().equals(WxConsts.XmlMsgType.VOICE)) {
            content = message.getRecognition();
        }
        //清理输入
        content = LanguageTool.removeUselessChars(content);
        content = LanguageTool.cleanVoiceError(content);

        if (LanguageTool.isGoBack(content)) {
            return goBack(message, session);
        }
        FoodState foodState = JsonTool.parse(session.getSessionData(), FoodState.class);
        StateTips stateTips = StateTips.from(foodState.getState());
        switch (stateTips){
            case INIT:
                if (Strings.isNullOrEmpty(content)) {
                    return buildMessage(message, stateTips.render(foodState, null));
                }
                foodState.setFoodName(content);
                stateTips = stateTips.next();
                foodState.setState(stateTips.getCode());
                session.changeData(JsonTool.serialize(foodState)).save();
                return buildMessage(message, stateTips.render(foodState, null));
            case NAME:
                int number = WeightTool.parseWeight(content);
                if (number <= 0) {
                    return buildMessage(message, stateTips.render(foodState, "WARNING：请输入合法重量数值！"));
                }
                stateTips = stateTips.next();
                foodState.setWeight(number);
                foodState.setState(stateTips.getCode());
                session.changeData(JsonTool.serialize(foodState)).save();
                return buildMessage(message, stateTips.render(foodState, null));
            case WEIGHT:
                content = content.replace("星", "");
                int star = NumberTool.getIntegerFromLiteral(content);
                if (star >= 1 && star <= 5) {
                    foodState.setStar(star);
                    stateTips = stateTips.next();
                    foodState.setState(stateTips.getCode());
                    session.changeData(JsonTool.serialize(foodState)).save();
                    return buildMessage(message, stateTips.render(foodState,null));
                }
                return buildMessage(message, stateTips.render(foodState, "WARNING：请输入合法数值评价【1-5】星"));
            case STAR:
                if (LanguageTool.isYes(content)) {
                    stateTips = stateTips.next();
                    session.change(WxUserState.INIT, "").save();
                    insertNewFoodRecord(session, foodState);
                } else if (LanguageTool.isNo(content)) {
                    stateTips = stateTips.prev();
                    foodState.setState(stateTips.getCode());
                    session.changeData(JsonTool.serialize(foodState)).save();
                } else {
                    return buildMessage(message, stateTips.render(foodState, "WARNING：请按照提示输入!）"));
                }
                return buildMessage(message, stateTips.render(foodState, ""));
            default:
                log.error("错误session状态，session={}, message={}", session, message);
                break;

        }
        return null;
    }


    private void insertNewFoodRecord(WxSession session, FoodState state) {
        FoodEatenLogPO eatenLogPO = new FoodEatenLogPO();
        WxUser user = session.getUser();
        eatenLogPO.setUserId(user.getOpenId());
        if (!Strings.isNullOrEmpty(user.getUserMobile())) {
            eatenLogPO.setUserMobile(user.getUserMobile());
        }
        eatenLogPO.setLogTimestamp(System.currentTimeMillis());
        eatenLogPO.setFoodName(state.getFoodName());
        eatenLogPO.setWeight(state.getWeight());
        eatenLogPO.setPreferenceStar(state.getStar());
        eatenLogPO.setLongitude(session.getLongitude());
        eatenLogPO.setLatitude(session.getLatitude());
        eatenLogMapper.insert(eatenLogPO);
        foodImageService.put(user.getOpenId(), eatenLogPO.getLogId());
    }

    private WxMpXmlOutMessage goBack(WxMpXmlMessage message, WxSession session) {
        FoodState foodState = JsonTool.parse(session.getSessionData(), FoodState.class);
        StateTips stateTips = StateTips.from(foodState.getState());
        if (stateTips == StateTips.INIT) {
            session.change(WxUserState.INIT, "").save();
            return buildMessage( message,defaultTips());
        }
        stateTips = stateTips.prev();
        foodState.setState(stateTips.getCode());
        session.changeData(JsonTool.serialize(foodState)).save();
        return buildMessage(message, stateTips.render(foodState, "（已返回上一步，请重新录入）"));
    }

    @Override
    public WxMpXmlOutMessage handleButton(WxMpXmlMessage message, WxSession session) {
        FoodState foodState = null;
        StateTips stateTips = null;
        if (Strings.isNullOrEmpty(session.getSessionData())) {
            foodState = new FoodState();
            foodState.setState(StateTips.INIT.getCode());
            session.changeData(JsonTool.serialize(foodState)).save();
            stateTips = StateTips.INIT;
        } else {
            foodState = JsonTool.parse(session.getSessionData(), FoodState.class);
            stateTips = StateTips.from(foodState.getState());
        }
        String text = stateTips.render(foodState, null);
        return buildMessage(message, text);
    }

    private enum StateTips {
        INIT(0, "请用语音或文字记录你吃的食物名字。" +
                "每次请记录“一种”食物名字；您可随时输入【回退】返回到上一步操作，也可以随时输入【取消】来退出整个记录流程"){
            @Override
            public String innerRender(FoodState state) {
                return getMessage();
            }
        },
        NAME(5, "您输入的食物名字为【{}】，请估计一下您的摄入分量，以克为单位，请输入数字\n" +
                "参考：\n" +
                "     一碗重量为150克\n" +
                "     一勺重量为15克\n" +
                "     一杯重量为100克\n" +
                "     更多重量参考菜单-用户手册") {
            @Override
            public String innerRender(FoodState state) {
               return getMessage().replace("{}", state.getFoodName());
            }
        },
        WEIGHT(10, "您已输入【{}】，请用(1-5)来评价您对该食物的喜好程度，数字越大喜好程度越高"){
            @Override
            public String innerRender(FoodState state) {
                return  getMessage().replace("{}",  state.foodName + state.weight + "克");
            }
        },
        STAR(15, "本次已输入的食物记录是【{}】，请输入【确认】来提交本次记录，或者输入【取消】放弃本次记录"){
            @Override
            public String innerRender(FoodState state) {
                return getMessage().replace("{}", state.foodName + state.weight + "克" +  state.star + "星");
            }
        },
        END(99, "记录已提交，您还可以上传一张该食物的图片辅助系统精确分析"){
            @Override
            public String innerRender(FoodState state) {
                return getMessage();
            }
        };
        private int code;
        private String message;

        StateTips(int code, String message) {
            this.code = code;
            this.message = message;
        }
        private static Map<Integer, StateTips> enumMap;
        private static List<StateTips> stateTips;
        static {
            enumMap = Stream.of(values()).collect(Collectors.toMap(l -> l.code, l -> l));
            stateTips = Arrays.asList(values());
        }

        public static StateTips from(int code) {
            return enumMap.getOrDefault(code, INIT);
        }

        protected abstract String innerRender(FoodState state);

        public String render(FoodState state, String appendText) {
            String result = this.innerRender(state);
            return Strings.isNullOrEmpty(appendText) ? result : result + "," + appendText;
        }

        private StateTips prev() {
            if (this == INIT) {
                return this;
            }
            int idx = stateTips.indexOf(this);
            return stateTips.get(idx - 1);
        }

        private StateTips next() {
            int idx = stateTips.indexOf(this);
            if (idx  != stateTips.size() - 1) {
                ++idx;
            }
            return stateTips.get(idx);
        }

        public int getCode() {
            return code;
        }

        public String getMessage() {
            return message;
        }
    }

    @Data
    private static class FoodState {
        private int state;
        private String foodName;
        private int weight;
        private int star;
        private String extend;
    }
}
