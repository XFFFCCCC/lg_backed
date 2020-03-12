package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 骨密度
public class BMD {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("TSCORE")
    private String tScore;                    // T值，受试者的数值与年轻健康成人的骨密度平均值的标准差

    @Field("ZSCORE")
    private String zScore;                    // Z值，受试者的数值与同年龄人群骨密度的平均值的标准差

    @Field("OI")
    private String oi;                         // 骨质指数，数值越大表示骨密度越高

    @Field("BQI")
    private String bqi;                        // 骨质指数，数值越大表示骨密度越高

    @Field("SOS")
    private String sos;                         // 超声声速

    @Field("YOUNG_ADULT")
    private String youngAdult;                // 成人百分比

    @Field("AGE_MATCHED")
    private String ageMatched;                // 年龄百分比

    @Field("BUA")
    private String bua;                         // BUA

    @Field("EOA")
    private String eoa;                         // 预期发生骨质疏松的年龄

    @Field("RRF")
    private String rrf;                         // 相对骨折风险

    @Field("PAB")
    private String pab;                         // 骨骼的生理年龄

    @Field("Result")
    private String result;                      // 诊断结果(-2、骨强度不足，-1、骨质疏松，0、正常)

    @Field("GraphBmp")
    private String graphBmp;

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;
}
