package com.pcl.healthism.bussiness.survey.lg.surveyscore;

import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.pcl.healthism.bussiness.survey.base.entity.Answer;
import lombok.Data;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ScoreService {

    public PhysiqueResult calculate(List<Answer> answers) {
        answers.sort(Comparator.comparingInt(Answer::getQuestionId));
        Integer[]options = answers.stream().map(Answer::getOptionId).toArray(Integer[]::new);
        Map<String, Double> score = PhysiqueBase.score(options);

        double pingHeScore = score.get("平和分");
        Map<String, Double> prefer = new HashMap<>();
        Map<String, Double> judge = new HashMap<>();
        score.forEach((k ,v) -> {
            if (!k.equals("平和分")) {
                if( v.compareTo(40.0d) >= 0) {
                    judge.put(k ,v);
                } else if (v.compareTo(40.0d) < 0 && v.compareTo(30.0d) >= 0) {
                    prefer.put(k ,v);
                }
            }
        });
        String phResult = "";
        if (pingHeScore >= 60.0d && prefer.isEmpty() && judge.isEmpty()) {
            phResult = "平和质";
        } else if (!judge.isEmpty()) {
            Optional<Map.Entry<String, Double>> op = judge.entrySet().stream()
                    .max(Comparator.comparing(Map.Entry::getValue));
            phResult = op.get().getKey().replace("分", "质");
        } else if (!prefer.isEmpty()) {
            if (pingHeScore >= 60.0) {
                phResult = "基本平和质";
            }
            Optional<Map.Entry<String, Double>> op = prefer.entrySet().stream()
                    .max(Comparator.comparing(Map.Entry::getValue));
            phResult = phResult + "倾向" + op.get().getKey().replace("分", "质");
        }
        else  {
            phResult = "基本平和质";
        }

        PhysiqueResult result = new PhysiqueResult();
        result.setResult(phResult);
        result.setScore(score);
        return result;
    }

    @Data
    public static class PhysiqueResult {
        private String result;
        private Map<String, Double> score;
    }

    private enum PhysiqueBase {
        PING_HE("平和分", Lists.newArrayList(Pair.of(1, true), Pair.of(2, false), Pair.of(7, false), Pair.of(8, false), Pair.of(21, false), Pair.of(27, false), Pair.of(53, true), Pair.of(54, false)), 8, 32),
        QI_XU("气虚分", Lists.newArrayList(Pair.of(2, true),Pair.of(3, true),Pair.of(4, true),Pair.of(5, true),Pair.of(6, true),Pair.of(7, true),Pair.of(22, true),Pair.of(26, true)), 8, 32),
        YANG_XU("阳虚分", Lists.newArrayList(Pair.of(17, true), Pair.of(18, true),Pair.of(19, true),Pair.of(21, true),Pair.of(22, true),Pair.of(52, true),Pair.of(55, true)), 7, 28),
        YING_XU("阴虚分", Lists.newArrayList(Pair.of(16, true),Pair.of(20, true),Pair.of(35, true),Pair.of(29, true),Pair.of(38, true),Pair.of(44, true),Pair.of(46, true),Pair.of(57, true)), 8, 32),
        TAN_SHI("痰湿分", Lists.newArrayList(Pair.of(13, true),Pair.of(15, true),Pair.of(28, true),Pair.of(42, true),Pair.of(49, true),Pair.of(50, true),Pair.of(51, true),Pair.of(58, true)), 8, 32),
        SHI_RE("湿热分",Lists.newArrayList(Pair.of(39, true),Pair.of(41, true),Pair.of(48, true),Pair.of(56, true),Pair.of(59, true),Pair.of(60, true)), 6, 24),
        XUE_YU("血瘀分", Lists.newArrayList(Pair.of(33, true),Pair.of(36, true),Pair.of(37, true),Pair.of(27, true),Pair.of(40, true),Pair.of(43, true),Pair.of(45, true)), 7, 28),
        QI_YU("气郁分", Lists.newArrayList(Pair.of(8, true),Pair.of(9, true),Pair.of(10, true),Pair.of(11, true),Pair.of(12, true),Pair.of(14, true),Pair.of(47, true)), 7, 28) ,
        TE_BING("特禀分", Lists.newArrayList(Pair.of(23, true),Pair.of(24, true),Pair.of(25, true),Pair.of(30, true),Pair.of(31, true),Pair.of(32, true),Pair.of(34, true)), 7, 28);

        private String name;
        private List<Pair<Integer, Boolean>> index;
        private int minus;
        private int divisor;

        PhysiqueBase(String name, List<Pair<Integer, Boolean>> index, int minus, int divisor) {
            this.name = name;
            this.index = index;
            this.minus = minus;
            this.divisor = divisor;
        }

        PhysiqueBase(String name) {
            this.name = name;
        }

        public static Map<String, Double> score(Integer[] options) {
            Preconditions.checkArgument( options !=null && options.length == 60);
            Map<String, Double> result = new HashMap<>();
            for (PhysiqueBase p : values()) {
                int sum = 0;
                for (Pair<Integer, Boolean> item : p.index) {
                    int idx = item.getFirst() - 1;
                    if (item.getSecond()) {
                        sum += options[idx];
                    } else {
                        sum += (6 - options[idx]);
                    }
                }
                double score = (sum - p.minus) * 1.0/p.divisor * 100;
                result.put(p.name, score);
            }
            return result;
        }
    }
}
