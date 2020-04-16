package com.pcl.healthism.dao.po;

import lombok.Data;

/**
 * 食物记录表
 */
@Data
public class FoodEatenLogPO {
    private int logId;
    private long logTimestamp; // 记录的时间戳
    private long messageId;    //消息Id
    private String userId;     // 用户账号
    private String userMobile=""; // 用户手机号
    private int logType;       // 食物记录类型，1：文本 2：语音 3：图像
    private String logContent=""; // 食物记录文本内容
    private String foodUrl="";    // 图片或语音存储的URL
    private double latitude;   //纬度
    private double longitude;  //经度
    private String foodName=""; //食物名字
    private String descFoodUrl=""; //补充描述食物记录的图片
    private int weight;   //重量，单位：克
    private int preferenceStar; //评分星级，【1-5】
    private int status;         // 0为正常，1为已删除
}
