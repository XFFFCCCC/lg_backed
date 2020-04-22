package com.pcl.healthism.bussiness.survey.temp;

import lombok.Data;

import java.util.List;

@Data
public class CdcAnswer {
    private int surveyId;
    private String openId;
    private String name;
    private String mobile;
    private String idCard;
    private List<Question> answers;


    @Data
    public static class Question {
        private int questionId;
        private String title;
        private List<Item> subAnswers;
    }

    @Data
    public static class Item {
        private String title;
        private List<String> option;
    }
}
