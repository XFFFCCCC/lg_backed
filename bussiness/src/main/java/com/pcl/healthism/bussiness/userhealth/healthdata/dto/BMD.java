package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 骨密度
public class BMD {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("TSCORE")
    private String tScore;                    // T值，受试者的数值与年轻健康成人的骨密度平均值的标准差

    @JsonProperty("ZSCORE")
    private String zScore;                    // Z值，受试者的数值与同年龄人群骨密度的平均值的标准差

    @JsonProperty("OI")
    private String oi;                         // 骨质指数，数值越大表示骨密度越高

    @JsonProperty("BQI")
    private String bqi;                        // 骨质指数，数值越大表示骨密度越高

    @JsonProperty("SOS")
    private String sos;                         // 超声声速

    @JsonProperty("YOUNG_ADULT")
    private String youngAdult;                // 成人百分比

    @JsonProperty("AGE_MATCHED")
    private String ageMatched;                // 年龄百分比

    @JsonProperty("BUA")
    private String bua;                         // BUA

    @JsonProperty("EOA")
    private String eoa;                         // 预期发生骨质疏松的年龄

    @JsonProperty("RRF")
    private String rrf;                         // 相对骨折风险

    @JsonProperty("PAB")
    private String pab;                         // 骨骼的生理年龄

    @JsonProperty("Result")
    private String result;                      // 诊断结果(-2、骨强度不足，-1、骨质疏松，0、正常)

    @JsonProperty("GraphBmp")
    private String graphBmp;

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judge;
}
