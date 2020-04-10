package com.pcl.healthism.bussiness.wxmp.common.service;

import com.pcl.healthism.bussiness.wxmp.callback.builder.WxTextBuilder;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUserState;
import com.pcl.healthism.bussiness.wxmp.common.service.session.WxSession;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutMessage;

public interface StateHandler {

    WxUserState type();

    WxMpXmlOutMessage handler(WxMpXmlMessage message, WxSession session);

    WxMpXmlOutMessage handleButton(WxMpXmlMessage message, WxSession session);

    default WxMpXmlOutMessage buildMessage(WxMpXmlMessage message, String content) {
        return new WxTextBuilder().build(content, message, null);
    }

    default String defaultTips() {
        return "若上报健康记录，请先单击菜单'上报-xx记录，即可记录情绪、食物或活动'。操作或选项输入方式可选择语音或文字";
    }
}
