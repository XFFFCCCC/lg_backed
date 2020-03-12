package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
public class ComprehensiveData {
    private String id;

    @Field("health_id")
    private String healthId;

    private String step;            // 步数

    private String wear;

    private String sedentary;       // 一天久坐时间

    private String activity;        // 一天活动时间

    @Field("light_sleep")
    private String lightSleep;      // 浅睡累计时间

    @Field("deep_sleep")
    private String deepSleep;       // 深睡累计时间

    @Field("turn_over_times")
    private String turnOverTimes;

    private String calorie;         // 消耗卡路里

    private String distance;        // 距离

    private String gps;

    private String pulse;

    @Field("upload_time")
    private String uploadTime;

    @Field("create_at")
    private String createAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;
}
