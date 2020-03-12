package com.pcl.healthism.bussiness.common.service.rest;

import com.pcl.healthism.bussiness.common.service.user.User;

public class RestMessage {
    private int func;
    private int module;
    private User user;
    private Object data;

    public RestMessage(int func, int module, User user, Object data) {
        this.func = func;
        this.module = module;
        this.user = user;
        this.data = data;
    }

    public int getFunc() {
        return func;
    }

    public int getModule() {
        return module;
    }

    public String getUserId() {
        return user.getUserId();
    }

    public String getUserName() {
        return user.getUserName();
    }

    public String getUserMobile() {
        return user.getMobile();
    }

    public Object getData() {
        return data;
    }

    @Override
    public String toString() {
        return "RestMessage{" +
                "func=" + func +
                ", module=" + module +
                ", user=" + user +
                ", data=" + data +
                '}';
    }
}
