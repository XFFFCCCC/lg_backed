package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 血糖
public class BloodSugar {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("BloodSugar")
    private String bloodSugar;                    // 血糖值

    @JsonProperty("BloodSugarType")
    private String bloodSugarType;                // 血糖类型(1、餐前血糖，2、餐后血糖，3、随机血糖)

    @JsonProperty("Result")
    private String result;                         // 结论(-1、低血糖，0、正常，1、偏高 2、高)

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judge;

}
