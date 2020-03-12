package com.pcl.healthism.bussiness.survey.lg.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Data
public class LgSurveyResult {
    private long timestamp;
    private String physique;
    private List<NameScore> scores;

    public final static LgSurveyResult EMPTY = new LgSurveyResult();

    public static LgSurveyResult from(long timestamp, String physique, Map<String, Double> scoreMap) {
        LgSurveyResult result = new LgSurveyResult();
        result.timestamp = timestamp;
        result.physique = physique;
        result.scores = scoreMap.entrySet().stream()
                .map(l -> new NameScore(l.getKey(), l.getValue()))
                .collect(Collectors.toList());
        return result;
    }

    @Data
    @AllArgsConstructor
    private static class NameScore {
        private String name;
        private double score;
    }
}
