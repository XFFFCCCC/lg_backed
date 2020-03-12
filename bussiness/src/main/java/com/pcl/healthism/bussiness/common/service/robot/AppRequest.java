package com.pcl.healthism.bussiness.common.service.robot;

import com.pcl.healthism.bussiness.common.service.user.User;
import com.pcl.healthism.bussiness.common.service.user.UserService;

public class AppRequest {
    private User user;
    private ModuleMessage moduleMessage; //自定义的传递消息内容，具体模块业务自行转换
    private int messageType;
    private int mediaType;
    private String mediaUrl;

    public AppRequest(String userId, ModuleMessage moduleMessage, int messageType, int mediaType, String mediaUrl) {
        this.user = UserService.getUser(userId);
        this.moduleMessage = moduleMessage;
        this.messageType = messageType;
        this.mediaType = mediaType;
        this.mediaUrl = mediaUrl;
    }

    public User getUser() { return user; }

    public String getUserId() {
        return user.getUserId();
    }

    public String getUserName() {
        return user.getUserName();
    }

    public String getUserMobile() {
        return user.getMobile();
    }

    public int getMediaType() {
        return mediaType;
    }

    public String getMediaUrl() {
        return mediaUrl;
    }

    public int getMessageType() {
        return messageType;
    }

    public int getFunc() {
        return moduleMessage.getFunc();
    }

    public int getModule() {
        return moduleMessage.getModule();
    }

    public Object getData() {
        return moduleMessage.getData();
    }

    public ModuleMessage getModuleMessage() {
        return moduleMessage;
    }

    @Override
    public String toString() {
        return "AppRequest{" +
                "userId='" + user.getUserId() + '\'' +
                ", userName='" + user.getUserName() + '\'' +
                ", func=" + getFunc() +
                ", module=" + getModule() +
                ", data=" + getData() +
                ", messageType=" + messageType +
                ", mediaType=" + mediaType +
                ", mediaUrl='" + mediaUrl + '\'' +
                '}';
    }
}
