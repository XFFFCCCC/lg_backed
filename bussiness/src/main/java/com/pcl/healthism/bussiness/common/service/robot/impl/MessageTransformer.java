package com.pcl.healthism.bussiness.common.service.robot.impl;

import cn.wildfirechat.pojos.SendMessageData;
import com.pcl.healthism.bussiness.common.service.robot.AppRequest;
import com.pcl.healthism.bussiness.common.service.robot.ModuleMessage;
import com.pcl.healthism.bussiness.common.tools.JsonTool;

public class MessageTransformer {

    public static AppRequest from(SendMessageData messageData) {
        ModuleMessage moduleMessage = JsonTool.parse(messageData.getPayload().getSearchableContent(), ModuleMessage.class);
        AppRequest dto = new AppRequest(
                messageData.getSender(),
                moduleMessage,
                messageData.getPayload().getType(),
                messageData.getPayload().getMediaType(),
                //TODO: 因为部署的内网机器不能访问210.22.22.136，所以临时替换，后续提交中心运维解决
                replaceIp(messageData.getPayload().getRemoteMediaUrl())
                );

        return dto;
    }

    private static String replaceIp(String ip) {
        if (null == ip) {
            return ip;
        }
        return ip.replace("210.22.22.136", "127.0.0.1");
    }

    private static class ExtraInfo {
        private int module;
        private int func;
        private Object data;

        public int getModule() {
            return module;
        }

        public void setModule(int module) {
            this.module = module;
        }

        public int getFunc() {
            return func;
        }

        public void setFunc(int func) {
            this.func = func;
        }

        public Object getData() {
            return data;
        }

        public void setData(Object data) {
            this.data = data;
        }
    }
}
