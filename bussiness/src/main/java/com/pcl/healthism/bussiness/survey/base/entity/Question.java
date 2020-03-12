package com.pcl.healthism.bussiness.survey.base.entity;

import lombok.Data;

import java.util.List;

@Data
public class Question {
    private int questionId;                 // 问题ID
    private String questionType;            // 问题类型
    private String questionDesc;            // 问题描述
    List<Option> options;              // 包含选项信息
}
