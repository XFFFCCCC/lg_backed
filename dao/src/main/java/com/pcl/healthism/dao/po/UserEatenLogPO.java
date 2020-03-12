package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class UserEatenLogPO {
    private int logId;
    private long timestamp; // 记录的时间戳
    private long messageId;    //消息Id
    private String userId;     // 用户账号
    private int type;       // 食物记录类型，1：文本 2：语音 3：图像
    private int weight;
    private int preferenceStar; //评分星级，【1-5】
    private String foodName; //食物名字

}
