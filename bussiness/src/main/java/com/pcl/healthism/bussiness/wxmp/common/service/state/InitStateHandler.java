package com.pcl.healthism.bussiness.wxmp.common.service.state;

import com.pcl.healthism.bussiness.wxmp.callback.builder.WxTextBuilder;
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

    @Override
    public WxUserState type() {
        return WxUserState.INIT;
    }

    @Override
    public WxMpXmlOutMessage handler(WxMpXmlMessage message, WxSession session) {
        return new WxTextBuilder().build("您的留言已收录,将会推送到医生侧查看！\n" + defaultTips(), message, null);
    }

    @Override
    public WxMpXmlOutMessage handleButton(WxMpXmlMessage message, WxSession session) {
        return null;
    }
}
