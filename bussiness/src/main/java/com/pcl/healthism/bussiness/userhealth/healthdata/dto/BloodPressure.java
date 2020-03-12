package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 血压
public class BloodPressure {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("HighPressure")
    private String highPressure;           // （收缩压）高压

    @JsonProperty("LowPressure")
    private String lowPressure;            // （舒张压）低压

    @JsonProperty("Pulse")
    private String pulse;                   // 脉搏

    @JsonProperty("Result")
    private String result;                  // 结论(-1、低压，0、正常，1、正常高压 2、轻度高压 3、中度高压 4、重度高压)

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judge;

    private String text;
}
