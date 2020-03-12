package com.pcl.healthism.bussiness.common.service.rest;

import lombok.Data;

@Data
public class RestRequest {
    private int module;
    private int func;
    private String userId;
    private Object data;
}
