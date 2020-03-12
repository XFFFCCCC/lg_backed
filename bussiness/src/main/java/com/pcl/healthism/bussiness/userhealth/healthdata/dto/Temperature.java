package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 体温值
public class Temperature {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("Temperature")
    private String temperature;            // 体温值

    @JsonProperty("Result")
    private String result;                  // 结论(-1、低温，0、正常，1、高温)

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judge;
}
