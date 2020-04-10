package com.pcl.healthism.bussiness.usercenter.wxmessage;

import com.pcl.healthism.bussiness.wxmp.callback.entitys.WxMessage;
import com.pcl.healthism.bussiness.wxmp.common.service.session.WxSession;
import com.pcl.healthism.dao.mapper.UserMessageMapper;
import com.pcl.healthism.dao.po.UserMessagePO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 将所有用户上传的消息都拦截存储
 */
@Service
@RequiredArgsConstructor
public class WxLeaveMessageService {

    private final UserMessageMapper userMessageMapper;
    private final WxMediaCenter mediaCenter;

    public UserMessagePO save(WxMessage message, WxSession session) {
        UserMessagePO messagePO = new UserMessagePO();
        messagePO.setAddTimestampMils(System.currentTimeMillis());
        messagePO.setModTimestampMils(System.currentTimeMillis());
        messagePO.setText(message.getMessageType() == WxMessage.Type.VOICE ?
                message.getRecognition() : message.getContent());
        messagePO.setUrl("");
        messagePO.setUserId(session.getUser().getOpenId());
        messagePO.setUserMobile(session.getUser().getUserMobile());
        switch (message.getMessageType()) {
            case VOICE:
                messagePO.setType(2);
                break;
            case TEXT:
                messagePO.setType(1);
                break;
            case IMAGE:
                messagePO.setType(3);
                break;
                default:break;
        }
        messagePO.setLatitude(session.getLatitude());
        messagePO.setLongitude(session.getLongitude());
        if (message.getMessageType() == WxMessage.Type.VOICE ||
                message.getMessageType() == WxMessage.Type.IMAGE) {
            messagePO.setUrl(mediaCenter.save(message));
        }
        userMessageMapper.insert(messagePO);
        return messagePO;
    }


}
