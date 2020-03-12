package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 身高体重
public class Height {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("Height")
    private String height;              // 身高

    @JsonProperty("Weight")
    private String weight;              // 体重

    @JsonProperty("BMI")
    private String bmi;                 // BMI

    @JsonProperty("IdealWeight")
    private String idealWeight;        // 理想体重

    @JsonProperty("Result")
    private String result;             // 结论(-1、消瘦，0、正常，1、超重，2、肥胖)

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judgeBmi;

    Judge judgeWeight;
}
