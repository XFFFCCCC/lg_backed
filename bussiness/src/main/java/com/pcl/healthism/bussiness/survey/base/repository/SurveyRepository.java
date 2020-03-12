package com.pcl.healthism.bussiness.survey.base.repository;

import com.pcl.healthism.bussiness.survey.base.dto.AddRequest;
import com.pcl.healthism.bussiness.survey.base.dto.AnswerRequest;
import com.pcl.healthism.bussiness.survey.base.dto.QueryRequest;
import com.pcl.healthism.bussiness.survey.base.entity.Survey;

public interface SurveyRepository {

    String add(AddRequest request);

    Survey query(QueryRequest queryRequest);


}
