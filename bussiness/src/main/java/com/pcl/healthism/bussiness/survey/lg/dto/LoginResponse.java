package com.pcl.healthism.bussiness.survey.lg.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {

    public final static LoginResponse FAILED = new LoginResponse(false, false, 0, "", "", "");

    private boolean success;
    private boolean answered;
    private int surveyId;
    private String name;
    private String mobile;
    private String idCard;
}
