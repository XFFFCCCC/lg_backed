package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ComprehensiveData {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    private String step;            // 步数

    private String wear;

    private String sedentary;       // 一天久坐时间

    private String activity;        // 一天活动时间

    @JsonProperty("light_sleep")
    private String lightSleep;      // 浅水累计时间

    @JsonProperty("deep_sleep")
    private String deepSleep;       // 深睡累计时间

    @JsonProperty("turn_over_times")
    private String turnOverTimes;

    private String calorie;         // 消耗卡路里

    private String distance;        // 距离

    private String gps;

    private String pulse;

    @JsonProperty("upload_time")
    private String uploadTime;

    @JsonProperty("create_at")
    private String createAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;
}
