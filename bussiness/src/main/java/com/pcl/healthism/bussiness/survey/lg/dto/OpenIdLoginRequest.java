package com.pcl.healthism.bussiness.survey.lg.dto;

import lombok.Data;

import java.util.List;

@Data
public class OpenIdLoginRequest {
    private String openId;
    private List<Integer> surveyIds;
}
