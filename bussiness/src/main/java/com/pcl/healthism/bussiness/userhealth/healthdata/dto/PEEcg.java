package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

import java.util.Base64;

@Data
// 12导心电
public class PEEcg {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("Hr")
    private String hr;                  // 心率值

    @JsonProperty("PAxis")
    private String pAxis;               // P轴

    @JsonProperty("QRSAxis")
    private String qrsAxis;             // QRS轴

    @JsonProperty("TAxis")
    private String tAxis;               // T轴

    @JsonProperty("PR")
    private String pr;                  // PR 间期

    @JsonProperty("QRS")
    private String qrs;                 // QRS 时限

    @JsonProperty("QT")
    private String qt;                  // QT 间期

    @JsonProperty("QTc")
    private String qtc;                 // QTc 间期

    @JsonProperty("RV5")
    private String rv5;                 // RV5 幅度

    @JsonProperty("SV1")
    private String sv1;                 // SV1 幅度

    @JsonProperty("EcgData")
    private String ecgData;             // 心电图数据

    @JsonProperty("EcgImg")
    private Base64 ecgImg;              // 心电波形图图片

    @JsonProperty("Result")
    private String result;              // 心电结论

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judge;
}
