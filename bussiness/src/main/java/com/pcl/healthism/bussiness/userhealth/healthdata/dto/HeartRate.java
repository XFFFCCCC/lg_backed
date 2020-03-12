package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
public class HeartRate {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    private String hr;

    @JsonProperty("check_start_time")
    private String checkStartTime;

    @JsonProperty("check_end_time")
    private String checkEndTime;

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judge;
}
