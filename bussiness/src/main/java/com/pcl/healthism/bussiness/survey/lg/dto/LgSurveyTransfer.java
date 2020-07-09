package com.pcl.healthism.bussiness.survey.lg.dto;

import com.pcl.healthism.bussiness.survey.base.entity.Answer;
import lombok.Data;

import java.util.List;

@Data
public class LgSurveyTransfer {
    List<Answer> answers;
    LgSurveyResult result;

    public final static LgSurveyTransfer EMPTY = new LgSurveyTransfer();
}
