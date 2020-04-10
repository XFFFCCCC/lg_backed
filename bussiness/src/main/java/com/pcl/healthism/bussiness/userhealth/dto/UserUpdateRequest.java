package com.pcl.healthism.bussiness.userhealth.dto;

import lombok.Data;

import java.util.Map;

@Data
public class UserUpdateRequest {
    private String openId;
    private Map<String, Object> data;
}
