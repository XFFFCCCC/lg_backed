package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Base64;

@Data
// 12导心电
public class PEEcg {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("Hr")
    private String hr;                  // 心率值

    @Field("PAxis")
    private String pAxis;               // P轴

    @Field("QRSAxis")
    private String qrsAxis;             // QRS轴

    @Field("TAxis")
    private String tAxis;               // T轴

    @Field("PR")
    private String pr;                  // PR 间期

    @Field("QRS")
    private String qrs;                 // QRS 时限

    @Field("QT")
    private String qt;                  // QT 间期

    @Field("QTc")
    private String qtc;                 // QTc 间期

    @Field("RV5")
    private String rv5;                 // RV5 幅度

    @Field("SV1")
    private String sv1;                 // SV1 幅度

    @Field("EcgData")
    private String ecgData;             // 心电图数据

    @Field("EcgImg")
    private Base64 ecgImg;              // 心电波形图图片

    @Field("Result")
    private String result;              // 心电结论

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;
}
