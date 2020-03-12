package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 总胆固醇
public class Chol {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("Chol")
    private String chol;                // 总胆固醇值

    @JsonProperty("Result")
    private String result;              // 结论(-1、低，0、正常，1、高  2、过高)

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judge;
}
