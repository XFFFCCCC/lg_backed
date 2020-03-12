package com.pcl.healthism.bussiness.food;

import com.pcl.healthism.dao.jdbc.FoodInfoJdbc;
import com.pcl.healthism.dao.po.FoodInfoPO;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 食物营养成分数据
 */
@Service
public class FoodInfo {

    private volatile Map<String, FoodInfoPO> foodInfoMap;

    private FoodInfoJdbc foodInfoJdbc;

    public FoodInfo(FoodInfoJdbc foodInfoJdbc) {
        this.foodInfoJdbc = foodInfoJdbc;
    }

    @PostConstruct
    private void init() {
        List<FoodInfoPO> allFoodInfos = foodInfoJdbc.queryAll();
        foodInfoMap = new HashMap<>();
        for (FoodInfoPO item : allFoodInfos) {
            foodInfoMap.put(item.getFoodName(), item);
        }
    }

    public List<FoodInfoPO> find(String name) {
        if (foodInfoMap == null || foodInfoMap.isEmpty()) {
            return Collections.emptyList();
        }
        return foodInfoMap.entrySet().stream()
                .filter(l -> l.getKey().contains(name))
                .map(Map.Entry::getValue)
                .collect(Collectors.toList());
    }

    public FoodInfoPO get(String foodName) {
        if (foodInfoMap == null) {
            return null;
        }
        return foodInfoMap.get(foodName);
    }

}
