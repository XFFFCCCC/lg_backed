package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 血红蛋白
public class Hb {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("Hb")
    private String hb;                  // 血红蛋白值

    @JsonProperty("Hct")
    private String hct;                 // 红细胞比容

    @JsonProperty("Result")
    private String result;              // 诊断结果(-1、血红蛋白偏低，0、正常，1血红蛋白偏高)

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judge;
}
