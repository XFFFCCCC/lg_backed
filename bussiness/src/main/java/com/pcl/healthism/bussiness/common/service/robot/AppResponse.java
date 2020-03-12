package com.pcl.healthism.bussiness.common.service.robot;

public class AppResponse {

    private AppRequest originRequest;
    private int func = -9999;
    private Object data = null;

    public AppResponse(AppRequest originRequest) {
        this.originRequest = originRequest;
    }

    public AppResponse func(int func) {
        this.func = func;
        return this;
    }

    public AppResponse data(Object data) {
        this.data = data;
        return this;
    }

    public void send() {
        if (data == null) {
            throw new IllegalArgumentException("please set the data send back to app");
        }
        //默认发送回消息来时的功能模块
        if (func == -9999) {
            func = originRequest.getFunc();
        }
        ModuleMessage message = new ModuleMessage(originRequest.getModule(), func, data);
        ImService.sendMessage(originRequest.getUserId(), message);
    }

}
