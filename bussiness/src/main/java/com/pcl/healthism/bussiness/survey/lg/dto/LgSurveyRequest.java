package com.pcl.healthism.bussiness.survey.lg.dto;

import lombok.Data;

@Data
public class LgSurveyRequest {
    private String openId;
    private String mobile;
    private String name;
    private String idCard;
    private int surveyId;

}
