package com.pcl.healthism.bussiness.wxmp.callback.handler;

import com.pcl.healthism.bussiness.wxmp.callback.builder.WxTextBuilder;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUserState;
import com.pcl.healthism.bussiness.wxmp.config.WxMpProperties;
import com.pcl.healthism.dao.mapper.ManagerMessageMapper;
import com.pcl.healthism.dao.mapper.WxUserSessionMapper;
import com.pcl.healthism.dao.po.ManagerMessagePO;
import com.pcl.healthism.dao.po.WxUserSessionPO;
import lombok.RequiredArgsConstructor;
import me.chanjar.weixin.common.session.WxSessionManager;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutMessage;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * @author Binary Wang(https://github.com/binarywang)
 */
@Component
@RequiredArgsConstructor
public class LocationHandler extends AbstractHandler {
    private final WxMpProperties wxMpProperties;
    private final ManagerMessageMapper messageMapper;
    private final WxUserSessionMapper userSessionMapper;

    @Override
    public WxMpXmlOutMessage handle(WxMpXmlMessage wxMessage,
                                    Map<String, Object> context, WxMpService wxMpService,
                                    WxSessionManager sessionManager) {
        if (wxMessage.getLatitude() != null) {
            saveUserGPSSession(wxMessage);
        }

        List<ManagerMessagePO> pos = messageMapper.queryPosted("manager", wxMessage.getFromUser(), 0);
        if (pos.isEmpty()) {
            return null;
        }
        ManagerMessagePO po = pos.get(0);
        po.setPosted(1);
        messageMapper.update(po);
        return new WxTextBuilder().build(po.getText(), wxMessage, wxMpService);
    }

    private void saveUserGPSSession(WxMpXmlMessage message) {
        WxUserSessionPO sessionPO = userSessionMapper.query(message.getFromUser());
        if (sessionPO == null) {
            sessionPO = new WxUserSessionPO();
            sessionPO.setData("");
            sessionPO.setUserId(message.getFromUser());
            sessionPO.setState(WxUserState.INIT.getCode());
            sessionPO.setModTimestampMils(System.currentTimeMillis());
            sessionPO.setLatitude(message.getLatitude());
            sessionPO.setLongitude(message.getLongitude());
            userSessionMapper.insert(sessionPO);
        } else {
            sessionPO.setLongitude(message.getLongitude());
            sessionPO.setLatitude(message.getLatitude());
            userSessionMapper.update(sessionPO);
        }
    }


}
