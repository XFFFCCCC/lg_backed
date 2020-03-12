package com.pcl.healthism.bussiness.wxmp.common.service;

import com.google.common.collect.Maps;
import com.pcl.healthism.bussiness.common.tools.LanguageTool;
import com.pcl.healthism.bussiness.food.FoodService;
import com.pcl.healthism.bussiness.wxmp.callback.builder.WxTextBuilder;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUserState;
import com.pcl.healthism.bussiness.wxmp.common.service.session.SessionFactory;
import com.pcl.healthism.bussiness.wxmp.common.service.session.WxSession;
import com.pcl.healthism.bussiness.wxmp.menu.MenuKey;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.api.WxConsts;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutMessage;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.File;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class WxUserStateService {

    private final List<StateHandler> handlers;
    private final SessionFactory sessionFactory;
    private final WxMediaDownloadService downloadService;
    private final FoodService foodService;

    private Map<WxUserState, StateHandler> stateHandlerMap;

    @PostConstruct
    private void init() {
        stateHandlerMap = Maps.uniqueIndex(handlers, l -> l.type());
    }

    public WxMpXmlOutMessage process(WxMpXmlMessage message) {
        WxSession session = sessionFactory.build(message.getFromUser());
        if (message.getMsgType().equals(WxConsts.XmlMsgType.IMAGE)) {
            processImage(message, session);
            return new WxTextBuilder().build("系统已收录图片", message, null);
        }
        if (processCancel(message, session)) {
            return new WxTextBuilder().build("本次记录已取消", message, null);
        }
        return stateHandlerMap.get(session.getState())
                .handler(message, session);
    }

    public WxMpXmlOutMessage processMenu(WxMpXmlMessage message) {
        WxUserState reportState = WxUserState.INIT;
        MenuKey key = MenuKey.from(message.getEventKey());
        switch (key) {
            case RECORD_EMOTION:
                reportState = WxUserState.EMOTION;
                break;
            case RECORD_FOOD:
                reportState = WxUserState.FOOD;
                break;
            case UNKNOWN:
                break;
        }
        WxSession session = sessionFactory.build(message.getFromUser());
        if (session.getState() == WxUserState.INIT) {
            session.change(reportState, "").save();
            return stateHandlerMap.get(reportState).handleButton(message, session);
        } else {
            if (session.getState() == reportState) {
                return stateHandlerMap.get(session.getState()).handleButton(message, session);
            } else {
                session.setForceCancelled(true);
                session.setFromState(session.getState());
                session.change(reportState, "").save();
                return stateHandlerMap.get(session.getState()).handleButton(message, session);
            }
        }
    }


    private boolean processCancel(WxMpXmlMessage message, WxSession session) {
        String content = message.getContent();
        if (message.getMsgType().equals(WxConsts.XmlMsgType.VOICE)) {
            content = message.getRecognition();
        }
        if (LanguageTool.isCancel(content)) {
            session.change(WxUserState.INIT, "").save();
            return true;
        }
        return false;
    }


    private void processImage(WxMpXmlMessage message, WxSession session) {
        File file = downloadService.download(message.getMediaId());
        if (file == null) {
           return;
        }
        foodService.processImage(file.getAbsolutePath(), session);
    }
}
