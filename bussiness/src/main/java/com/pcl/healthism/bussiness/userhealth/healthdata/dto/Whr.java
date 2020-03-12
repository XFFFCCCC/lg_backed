package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 腰臀比
public class Whr {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("Waistline")
    private String waistline;                // 腰围

    @JsonProperty("Hipline")
    private String hipline;                  // 臀围

    @JsonProperty("Whr")
    private String whr;                      // 腰臀比

    @JsonProperty("Result")
    private String result;                  //  结论(0:正常，1：中心性肥胖)

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judgeWaistline;

    Judge judgeWhr;
}
