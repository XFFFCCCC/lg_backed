package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class OptionPO {
    private int id;
    private int optionId;           // 选项ID
    private String optionDesc;      // 选项内容
    private int questionId;         // 所属问题ID
    private int surveyId;           // 所属选问卷D
}
