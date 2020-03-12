package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
// 心血管
public class Cardiovascular {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("HeartFunction1")
    private String heartFunction1;                     // 心脏功能

    @JsonProperty("VascularCondition1")
    private String vascularCondition1;                // 心血管状况

    @JsonProperty("HeartFunction2")
    private String heartFunction2;                     // 心脏功能-简化数据

    @JsonProperty("VascularCondition2")
    private String vascularCondition2;                // 心血管状况-简化数据

    @JsonProperty("Result")
    private String result;                             // 诊断结果

    @JsonProperty("SV")
    private String sv;                                  // SV

    @JsonProperty("CO")
    private String co;                                  // CO

    @JsonProperty("HOV")
    private String hov;                                 // HOV

    @JsonProperty("CMBV")
    private String cmbv;                                // CMBV

    @JsonProperty("TPR")
    private String tpr;                                 // TPR

    @JsonProperty("PAWP")
    private String pawp;                                // PAWP

    @JsonProperty("N")
    private String n;                                   // N

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

}
