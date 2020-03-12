package com.pcl.healthism.bussiness.manager.dto;

import lombok.Data;

@Data
public class FoodRecord {
    private long messageId;
    private String foodName; //食物名字
    private int star;        //几星
    private int weight;      //重量
    private String dateTime; //时间
}
