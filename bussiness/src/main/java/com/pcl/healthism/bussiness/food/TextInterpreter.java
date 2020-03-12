package com.pcl.healthism.bussiness.food;

import java.time.Period;
import java.util.Map;
import java.util.stream.Collectors;

public interface TextInterpreter {

    Result solve(String text);

    class Result {
        Intent intent;
        Object data;

        public Result(Intent intent, Object data) {
            this.intent = intent;
            this.data = data;
        }

        public Intent getIntent() {
            return intent;
        }


        public <T> T getData() {
            return (T) data;
        }


    }

    class Query {
        private Period period;  // 时间段
        private int meters;     //距离

        public Period getPeriod() {
            return period;
        }

        public void setPeriod(Period period) {
            this.period = period;
        }

        public int getMeters() {
            return meters;
        }

        public void setMeters(int meters) {
            this.meters = meters;
        }
    }

    class Record {
        private Map<String, Integer> foodWeight;
        private int star;

        public Map<String, Integer> getFoodWeight() {
            return foodWeight;
        }

        public void setFoodWeight(Map<String, Integer> foodWeight) {
            this.foodWeight = foodWeight;
        }

        public boolean isEmpty() {
            return foodWeight == null || foodWeight.isEmpty();
        }

        public int getStar() {
            return star;
        }

        public void setStar(int star) {
            this.star = star;
        }

        @Override
        public String toString() {
            return "Star = " + star + "\n" + foodWeight.entrySet().stream()
                    .map(entry -> "(" + entry.getKey() + ", " + entry.getValue() + ")")
                    .collect(Collectors.joining(", "));
        }
    }

    enum Intent {
        QUERY,
        RECORD,
        UNKNOWN
    }

}
