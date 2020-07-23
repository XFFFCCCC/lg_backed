package com.pcl.healthism.bussiness.survey.lg.dto;

import com.pcl.healthism.bussiness.survey.base.entity.Answer;
import lombok.Data;

import java.util.List;

@Data
public class LgMentalTransfer {
    private List<Answer> answers;
    private Result result;
    private long timestamp;

    public final static LgMentalTransfer EMPTY = new LgMentalTransfer();

    @Data
    public static class Result {

        private double anxietyScore;
        private double depressionScore;
        private String anxietyDesc;
        private String depressionDesc;
        private String suggestion;
    }
}
