package com.pcl.healthism.dao.po;

import lombok.Data;

/**
 * 食物营养成分信息表
 */
@Data
public class FoodInfoPO {
    private int foodId;
    private String foodName;    //食物名字
    private double calories;       //热量(大卡)
    private double carbohydrates;  //碳水化合物(克)
    private double fat;            //脂肪(克)
    private double protein;        //蛋白质(克)
    private double cellulose;      //纤维素(克)
}
