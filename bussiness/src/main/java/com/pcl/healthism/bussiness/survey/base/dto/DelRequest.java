package com.pcl.healthism.bussiness.survey.base.dto;

import lombok.Data;

@Data
public class DelRequest {
    int surveyId;
    int questionId;
    int optionId;
}
