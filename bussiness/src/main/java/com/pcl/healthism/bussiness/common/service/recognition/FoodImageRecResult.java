package com.pcl.healthism.bussiness.common.service.recognition;

import java.util.ArrayList;
import java.util.List;

/***
 * 食物图片识别结果
 */
public class FoodImageRecResult {

    private List<FoodItem> foodItems = new ArrayList<>();

    public final static FoodImageRecResult NOT_FOOD =
            new FoodImageRecResult();

    public boolean isFood() {
        return !foodItems.isEmpty();
    }

    public boolean addFoodItem(String name, double probability) {
        return foodItems.add(new FoodItem(name, probability));
    }

    public List<FoodItem> getFoodItems() {
        return foodItems;
    }

    @Override
    public String toString() {
        return "FoodImageRecResult{" +
                "isFood=" + isFood() +
                "foodItems=" + foodItems +
                '}';
    }

    public static class FoodItem {
        private String name;
        private double probability;

        private FoodItem(String name, double probability) {
            this.name = name;
            this.probability = probability;
        }

        public String getName() {
            return name;
        }

        public double getProbability() {
            return probability;
        }

        @Override
        public String toString() {
            return "FoodItem{" +
                    "name='" + name + '\'' +
                    ", probability=" + probability +
                    '}';
        }
    }
}
