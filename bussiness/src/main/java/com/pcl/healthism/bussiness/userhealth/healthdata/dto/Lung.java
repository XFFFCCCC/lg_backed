package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 肺活量
public class Lung {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("Lung")
    private String lung;                    // 肺活量

    @JsonProperty("FVC")
    private double fvc;                     // 用力肺活量

    @JsonProperty("FEV1")
    private double fev1;                    // 用力呼气1秒量

    @JsonProperty("PEF")
    private double pef;                     // 呼气峰值流速

    @JsonProperty("PEF25")
    private double pef25;                   // 25% 肺活量时的用力呼气流速

    @JsonProperty("PEF75")
    private double pef75;                   // 75% 肺活量时的用力呼气流速

    @JsonProperty("PEF2575")
    private double pef2575;                 // 25% 肺活量到75%肺活量之间的平均呼气流速

    @JsonProperty("Result")
    private String result;                  // 结果（暂无）

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judge;
}
