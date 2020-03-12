package com.pcl.healthism.bussiness.survey.base.entity;


import lombok.Data;

import java.util.List;

@Data
public class Survey  {
    private int surveyId;                         // 问卷ID
    private String surveyTitle;                   // 问卷名称
    private String surveyDesc;                    // 问卷描述
    List<Question> question;                       // 问卷包含的问题信息
}
