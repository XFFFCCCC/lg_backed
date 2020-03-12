package com.pcl.healthism.dao.po;

import lombok.Data;

import java.util.List;

@Data

/*问卷信息*/
public class SurveyPO {
    private int id;
    private int surveyId;                        // 问卷ID
    private String surveyTitle;                  // 问卷名称
    private String surveyDesc;                   // 问卷描述
}
