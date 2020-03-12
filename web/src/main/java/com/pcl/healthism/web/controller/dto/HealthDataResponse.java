package com.pcl.healthism.web.controller.dto;

public class HealthDataResponse {

    private String success;

    private String message;

    private HealthDataResponse() {}

    public String getMessage() {
        return message;
    }

    public String getSuccess() {
        return success;
    }

    public static HealthDataResponse success() {
        HealthDataResponse rsp = new HealthDataResponse();
        rsp.success = "true";
        rsp.message = "上传成功";
        return rsp;
    }

    public static HealthDataResponse fail(String errorMessage) {
        HealthDataResponse rsp = new HealthDataResponse();
        rsp.success = "false";
        rsp.message = errorMessage;
        return rsp;
    }

}
