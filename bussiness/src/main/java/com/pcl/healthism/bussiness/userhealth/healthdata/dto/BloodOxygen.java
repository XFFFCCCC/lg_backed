package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 血氧
public class BloodOxygen {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("Oxygen")
    private String oxygen;                       // 血氧值

    @JsonProperty("OxygenList")
    private String oxygenList;                  // 血氧列表值

    @JsonProperty("Bpm")
    private String bpm;                         // 脉率值

    @JsonProperty("BpmList")
    private String bpmList;                     // 脉率列表值

    @JsonProperty("Result")
    private String result;                      // 结论(-1、低血氧，0、正常血氧)

    @JsonProperty("StartTime")
    private String startTime;                   // 开始时间

    @JsonProperty("EndTime")
    private String endTime;                     // 结束时间

    @JsonProperty("SecondCount")
    private String secondCount;                 // 总测量秒数

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deleteAt;

    Judge judge;
}
