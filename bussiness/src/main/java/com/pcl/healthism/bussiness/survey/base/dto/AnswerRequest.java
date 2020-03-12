package com.pcl.healthism.bussiness.survey.base.dto;

import com.pcl.healthism.bussiness.survey.base.entity.Answer;
import lombok.Data;

import java.util.List;

@Data
public class AnswerRequest {
    private String userId;                       // 用户Id
    private int surveyId;
    List<Answer> answers;
    private long investTimeStamp;              // 参与答题的时间戳

}
