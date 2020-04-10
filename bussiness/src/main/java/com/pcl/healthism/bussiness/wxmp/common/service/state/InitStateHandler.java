package com.pcl.healthism.bussiness.wxmp.common.service.state;

import com.pcl.healthism.bussiness.usercenter.wxmessage.WxLeaveMessageService;
import com.pcl.healthism.bussiness.wxmp.callback.builder.WxTextBuilder;
import com.pcl.healthism.bussiness.wxmp.callback.entitys.WxMessage;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUserState;
import com.pcl.healthism.bussiness.wxmp.common.service.StateHandler;
import com.pcl.healthism.bussiness.wxmp.common.service.session.WxSession;
import lombok.RequiredArgsConstructor;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutMessage;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InitStateHandler implements StateHandler {

    private final WxLeaveMessageService leaveMessageService;

    @Override
    public WxUserState type() {
        return WxUserState.INIT;
    }

    @Override
    public WxMpXmlOutMessage handler(WxMpXmlMessage message, WxSession session) {
        leaveMessageService.save(WxMessage.from(message), session);
        return new WxTextBuilder().build("您的留言已收录！\n" + defaultTips(), message, null);
    }

    @Override
    public WxMpXmlOutMessage handleButton(WxMpXmlMessage message, WxSession session) {
        return null;
    }
}
