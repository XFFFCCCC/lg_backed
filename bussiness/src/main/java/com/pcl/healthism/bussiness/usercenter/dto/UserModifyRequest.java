package com.pcl.healthism.bussiness.usercenter.dto;

import lombok.Data;

@Data
public class UserModifyRequest {
    private String openId;
    private String phoneNumber;
}
