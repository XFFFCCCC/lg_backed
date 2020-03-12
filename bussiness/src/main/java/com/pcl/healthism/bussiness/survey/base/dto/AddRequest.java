package com.pcl.healthism.bussiness.survey.base.dto;

import com.pcl.healthism.bussiness.survey.base.entity.Question;
import lombok.Data;

import java.util.List;

@Data
public class AddRequest {
    private int surveyId;                         // 问卷ID
    private String surveyTitle;                   // 问卷名称
    private String surveyDesc;                    // 问卷描述
    List<Question> question;                       // 问题选项
}
