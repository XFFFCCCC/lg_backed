package com.pcl.healthism.bussiness.manager.impl;

import com.google.common.collect.Sets;
import com.pcl.healthism.bussiness.common.service.ModuleType;
import com.pcl.healthism.bussiness.common.service.robot.AppRequest;
import com.pcl.healthism.bussiness.common.service.robot.AsyncRobotInterceptor;
import com.pcl.healthism.dao.mapper.UserMessageMapper;
import com.pcl.healthism.dao.po.UserMessagePO;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Set;

/**
 * 将所有用户上传的消息都拦截存储
 */
@Service
public class UserRobotMessageInterceptorImpl implements AsyncRobotInterceptor {

    private UserMessageMapper userMessageMapper;
    private UserMediaManager mediaManager;
    private final static Set<Integer> ALLOWED_TYPES =Sets.newHashSet(1, 2, 3);

    public UserRobotMessageInterceptorImpl(UserMessageMapper userMessageMapper, UserMediaManager mediaManager) {
        this.userMessageMapper = userMessageMapper;
        this.mediaManager = mediaManager;
    }


    @Override
    public void invoke(AppRequest request) {
        if (request.getModule() != ModuleType.FOOD.getCode() ||
                !ALLOWED_TYPES.contains(request.getMediaType())) {
            return;
        }
        LinkedHashMap<String, Object> data = (LinkedHashMap<String, Object>) request.getData();
        String content = data.getOrDefault("content", "").toString();
        UserMessagePO message = new UserMessagePO();
        message.setAddTimestampMils(System.currentTimeMillis());
        message.setModTimestampMils(System.currentTimeMillis());
        message.setText(content);
        message.setUrl("");
        message.setUserId(request.getUserId());
        message.setUserMobile(request.getUserMobile());
        message.setType(request.getMessageType());
        message.setLatitude((double)data.get("latitude"));
        message.setLongitude((double)data.get("longitude"));
        if (request.getMessageType() == 2 || request.getMessageType() == 3) {
            message.setUrl(mediaManager.saveAndGet(request.getMediaUrl(), request.getMediaType()));
        }
        userMessageMapper.insert(message);
    }

}
