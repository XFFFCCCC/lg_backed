package com.pcl.healthism.dao.po;

import lombok.Data;

import java.util.List;

@Data

/*问题信息*/
public class QuestionPO {
    private int id;                      // 记录ID
    private int questionId;                 // 问题ID
    private String questionDesc;            // 问题描述
    private String questionType;            // 问题类型
    private int surveyId;                   // 所属问卷ID
}
