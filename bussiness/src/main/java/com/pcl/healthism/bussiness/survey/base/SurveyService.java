package com.pcl.healthism.bussiness.survey.base;

import com.pcl.healthism.bussiness.survey.base.dto.AnswerRequest;

public interface SurveyService {

    int addSurveyAnswer(AnswerRequest answerRequest);

}
