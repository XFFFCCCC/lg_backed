package com.pcl.healthism.bussiness.survey.cdc;

import lombok.Data;

import java.util.List;

@Data
public class CdcHabit {
    private List<Question> answers;
    private long timestamp;

    public final static CdcHabit EMPTY = new CdcHabit();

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
