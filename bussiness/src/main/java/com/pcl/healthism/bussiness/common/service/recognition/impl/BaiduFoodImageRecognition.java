package com.pcl.healthism.bussiness.common.service.recognition.impl;

import com.baidu.aip.imageclassify.AipImageClassify;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.type.TypeReference;
import com.pcl.healthism.bussiness.common.service.recognition.FoodImageRecResult;
import com.pcl.healthism.bussiness.common.service.recognition.FoodImageRecognition;
import com.pcl.healthism.bussiness.common.tools.JsonTool;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.*;

@Service
public class BaiduFoodImageRecognition implements FoodImageRecognition {
    private static final String APP_ID = "16832801";
    private static final String API_KEY = "vkzlPCrRr57tTfRhebu4FY4E";
    private static final String SECRET_KEY = "CSP4O47pDZglbb0KWVztynCLwCxEgo3p";

    private AipImageClassify aipImageClassify;
    private static HashMap<String, String> dishOptions;
    private static HashMap<String, String> ingredientOptions;

    private static final TypeReference<List<DishItem>> DISH_RESULT_TYPE
            = new TypeReference<List<DishItem>>() {};
    private static final TypeReference<List<IngredientItem>> INGREDIENT_RESULT_TYPE
            = new TypeReference<List<IngredientItem>>() {};

    private final static Logger LOG = LoggerFactory.getLogger(BaiduFoodImageRecognition.class);

    private ExecutorService executorService = Executors.newFixedThreadPool(4);

    @PostConstruct
    private void init() {
        aipImageClassify = new AipImageClassify(APP_ID, API_KEY, SECRET_KEY);
        // 可选：设置网络连接参数
        aipImageClassify.setConnectionTimeoutInMillis(2000);
        aipImageClassify.setSocketTimeoutInMillis(60000);

        dishOptions = new HashMap<>();
        dishOptions.put("top_num", "3");
        dishOptions.put("filter_threshold", "0.7");
        dishOptions.put("baike_num", "0");

        ingredientOptions = new HashMap<>();
        ingredientOptions.put("top_num", "3");
    }

    @Override
    public Future<FoodImageRecResult> asyncRecognition(String imageFilePath) {
        return executorService.submit(() -> recognition(imageFilePath));
    }

    private FoodImageRecResult recognition(String imageUrl) {
        List<DishItem> dishItems  = dishDetect(imageUrl);
        //如果没有返回或者是非菜，择尝试果蔬识别
        if (dishItems.isEmpty() || dishItems.get(0).isNotDish()) {
            List<IngredientItem> ingredientItems = ingredient(imageUrl);
            if (ingredientItems.isEmpty() || ingredientItems.get(0).isNotIngredient()) {
                return FoodImageRecResult.NOT_FOOD;
            }
            FoodImageRecResult result = new FoodImageRecResult();
            ingredientItems.stream().filter(l -> l.getScore() >= 0.2)
                    .forEach(l -> result.addFoodItem(l.getName(), l.getScore()));
            return result;
        }
        FoodImageRecResult result = new FoodImageRecResult();
        dishItems.stream().filter(l -> l.getProbability() >= 0.2)
                .forEach(l -> result.addFoodItem(l.getName(), l.getProbability()));
        return result;
    }


    private List<DishItem> dishDetect(String imageUrl) {
        JSONObject result = aipImageClassify.dishDetect(imageUrl , dishOptions);
        LOG.debug("result={}", result);
        if (result.has("error_code")) {
            LOG.error("detect dish error,url={},result={}", imageUrl, result);
            return Collections.emptyList();
        }
        return JsonTool.parse(result.getJSONArray("result").toString(), DISH_RESULT_TYPE);
    }

    private List<IngredientItem> ingredient(String imageUrl) {
        JSONObject result = aipImageClassify.ingredient(imageUrl , ingredientOptions);
        LOG.debug("result={}", result);
        if (result.has("error_code")) {
            LOG.error("detect dish error,url={},result={}", imageUrl, result);
            return Collections.emptyList();
        }
        return JsonTool.parse(result.getJSONArray("result").toString(), INGREDIENT_RESULT_TYPE);
    }


    private static class DishItem {
        private double calorie;
        @JsonProperty("has_calorie")
        private boolean hasCalorie;
        private String name;
        private  double probability;

        public boolean isNotDish() {
            return name == null || name.equals("非菜");
        }

        public double getCalorie() {
            return calorie;
        }

        public void setCalorie(double calorie) {
            this.calorie = calorie;
        }

        public boolean isHasCalorie() {
            return hasCalorie;
        }

        public void setHasCalorie(boolean hasCalorie) {
            this.hasCalorie = hasCalorie;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getProbability() {
            return probability;
        }

        public void setProbability(double probability) {
            this.probability = probability;
        }
    }

    private static class IngredientItem {
        private String name;
        private double score;

        public boolean isNotIngredient() {
            return name == null || name.equals("非果蔬食材");
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getScore() {
            return score;
        }

        public void setScore(double score) {
            this.score = score;
        }
    }

}
