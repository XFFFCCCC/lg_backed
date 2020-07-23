package com.pcl.healthism.bussiness.survey.lg.surveyscore;

import com.pcl.healthism.bussiness.survey.base.entity.Answer;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

@Service
public class MentalScoreService {
    private static Level[] ANXIETY_LEVEL = new Level[]{
            new Level(0, 49, "正常"),
            new Level(50, 59, "轻度焦虑"),
            new Level(60, 69, "中度焦虑"),
            new Level(70, 100, "重度焦虑")
    };
    private static Level[] DEPRESSION_LEVEL = new Level[]{
            new Level(0, 52, "正常"),
            new Level(53, 62, "轻度抑郁"),
            new Level(63, 72, "中度抑郁"),
            new Level(73, 100, "重度抑郁")
    };

    private static int[] ANXIETY_REVERSE = new int[] {5, 9, 13, 17, 19};
    private static int[] DEPRESSION_REVERSE = new int[]{22, 25, 26, 31, 32, 34, 36, 37, 38, 40};

    public MentalResult calculate(List<Answer> answers) {
        double anxietyScore = answers.stream()
                .filter(l -> l.getQuestionId() <= 20)
                .map(l -> Arrays.binarySearch(ANXIETY_REVERSE, l.getQuestionId()) >=0 ? 5 - l.getOptionId() : l.getOptionId())
                .reduce(0, Integer::sum) * 1.25 + 0.0001;

        double depressionScore = answers.stream()
                .filter(l -> l.getQuestionId() > 20)
                .map(l -> Arrays.binarySearch(DEPRESSION_REVERSE, l.getQuestionId()) >=0 ? 5 - l.getOptionId() : l.getOptionId())
                .reduce(0, Integer::sum) * 1.25 + 0.0001;

        MentalResult result = new MentalResult();
        result.setAnxietyScore(anxietyScore);
        result.setDepressionScore(depressionScore);

        Stream.of(ANXIETY_LEVEL).filter(l -> l.h >= (int)anxietyScore && l.l <= (int)anxietyScore)
                .findFirst()
                .ifPresent(value -> result.setAnxietyDesc(value.desc));

        Stream.of(DEPRESSION_LEVEL).filter(l -> l.h >= (int)depressionScore && l.l <= (int)depressionScore)
                .findFirst()
                .ifPresent(value -> result.setDepressionDesc(value.desc));

        buildSuggestion(result);
        return result;
    }

    private void buildSuggestion(MentalResult result) {
        if (result.getAnxietyDesc().equals("正常") && result.getDepressionDesc().equals("正常")) {
            result.setSuggestion("亲，您现在各项指标都很正常,请注意自我保重哟!");
        } else if(!result.getAnxietyDesc().equals("正常") && !result.getDepressionDesc().equals("正常")) {
            result.setSuggestion("亲，您现在已经是"+ result.getAnxietyDesc() + "和" + result.getDepressionDesc() + "了");
        } else if(!result.getAnxietyDesc().equals("正常")) {
            result.setSuggestion("亲，您现在已经是"+ result.getAnxietyDesc() + "了");
        } else {
            result.setSuggestion("亲，您现在已经是"+ result.getDepressionDesc() + "了");
        }
    }

    @Data
    public static class MentalResult {
        private double anxietyScore;
        private double depressionScore;
        private String anxietyDesc;
        private String depressionDesc;
        private String suggestion;
    }

    private static class Level {
        private int l;
        private int h;
        private String desc;

        public Level(int l, int h, String desc) {
            this.l = l;
            this.h = h;
            this.desc = desc;
        }
    }
}
