package com.pcl.healthism.bussiness.food.impl;

import com.pcl.healthism.bussiness.common.service.recognition.NaturalLanguageProcessing;
import com.pcl.healthism.bussiness.common.tools.NumberTool;
import com.pcl.healthism.bussiness.food.TextInterpreter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Period;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class SyntaxBasedTextInterpreter implements TextInterpreter {
    private static Pattern queryPattern = Pattern.compile("(什么|多少)");
    private static Pattern recordPattern = Pattern.compile("([吃喝])");
    private static Pattern starPattern = Pattern.compile("(?<star>[一二两俩三仨四五]|[1-5])星");
    private static Pattern distancePattern = Pattern.compile("(?<distance>[一二三四五六七八九十][零一二三四五六七八九十百千万]*?|[1-9]\\d*)(?<quantifier>千?米|k?m|公?里)");
    private static Pattern periodPattern = Pattern.compile("(?<period>[天周月])");

    private static final Map<Character, Integer> charToStar = Stream.of(new Object[][]{
            {'一', 1}, {'二', 2}, {'两', 2}, {'俩', 2}, {'三', 3}, {'仨', 3}, {'四', 4}, {'五', 5},
            {'1', 1}, {'2', 2}, {'3', 3}, {'4', 4}, {'5', 5}
    }).collect(Collectors.toMap(data -> (Character) data[0], data -> (Integer) data[1]));
    private static final Map<String, Integer> distanceQuantifierToRatio = Stream.of(new Object[][]{
            {"m", 1}, {"米", 1}, {"里", 500}, {"km", 1000}, {"千米", 1000}, {"公里", 1000}
    }).collect(Collectors.toMap(data -> (String) data[0], data -> (Integer) data[1]));
    private static final Map<String, Period> strToPeriod = Stream.of(new Object[][]{
            {"天", Period.ofDays(1)}, {"周", Period.ofWeeks(1)}, {"月", Period.ofMonths(1)}
    }).collect(Collectors.toMap(data -> (String) data[0], data -> (Period) data[1]));

    private static final Result UNKNOWN = new Result(Intent.UNKNOWN, null);
    private static final int DEFAULT_WEIGHT = 100;
    private static final int DEFAULT_STAR = 3;

    @Autowired
    private NaturalLanguageProcessing nlp;

    private Logger logger = LoggerFactory.getLogger(SyntaxBasedTextInterpreter.class);

    private Intent intent(String text) {
        boolean isQuery = queryPattern.matcher(text).find();
        if (isQuery) return Intent.QUERY;

        boolean isRecord = recordPattern.matcher(text).find();
        if (isRecord) return Intent.RECORD;

        logger.debug("the intent of '{}' is UNKNOWN", text);
        return Intent.UNKNOWN;
    }

    @Override
    public Result solve(String text) {
        // text = getCorrectText(text);
        final Intent intent = intent(text);
        switch (intent) {
            case RECORD:
                return solveRecord(text);
            case QUERY:
                return solveQuery(text);
        }
        return UNKNOWN;
    }

    private Result solveRecord(String text) {
        FoodRecordDependencyTree dependencyTree = new FoodRecordDependencyTree(nlp, text);
        Result result = dependencyTree.solve();
        if (result.getIntent().equals(Intent.UNKNOWN)) return UNKNOWN;
        Record data = result.getData();

        // 默认重量
        for (Map.Entry<String,Integer> entry : data.getFoodWeight().entrySet()) {
            if (entry.getValue() < 0) data.getFoodWeight().put(entry.getKey(), DEFAULT_WEIGHT);
        }
        // 默认评级
        Matcher matcher = starPattern.matcher(text);
        if (matcher.find()) {
            String starStr = matcher.group("star");
            int star = charToStar.get(starStr.charAt(0));
            data.setStar(star);
        } else {
            data.setStar(DEFAULT_STAR);
        }

        return result;
    }

    private Result solveQuery(String text) {
        int distance = -1;
        Matcher distanceMatcher = distancePattern.matcher(text);
        if (distanceMatcher.find()) {
            String distanceStr = distanceMatcher.group("distance");
            distance = NumberTool.getIntegerFromLiteral(distanceStr);
            String quantifier = distanceMatcher.group("quantifier");
            int ratio = distanceQuantifierToRatio.get(quantifier);
            distance = distance * ratio;
        }

        Period period = Period.ZERO;
        Matcher periodMatcher = periodPattern.matcher(text);
        if (periodMatcher.find()) {
            String periodStr = periodMatcher.group("period");
            period = strToPeriod.get(periodStr);
        }
        Query query = new Query();
        query.setPeriod(period);
        query.setMeters(distance);
        return new Result(Intent.QUERY, query);
    }

    private String getCorrectText(String text) {
        String result = text;
        try {
            result = nlp.asyncErrorCorrection(text).get();
        } catch (Exception e) {
            logger.error("error when running error correction");
        }
        return result;
    }
}
