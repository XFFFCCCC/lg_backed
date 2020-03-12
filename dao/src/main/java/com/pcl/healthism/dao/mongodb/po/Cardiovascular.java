package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 心血管
public class Cardiovascular {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("HeartFunction1")
    private String heartFunction1;                     // 心脏功能

    @Field("VascularCondition1")
    private String vascularCondition1;                // 心血管状况

    @Field("HeartFunction2")
    private String heartFunction2;                     // 心脏功能-简化数据

    @Field("VascularCondition2")
    private String vascularCondition2;                // 心血管状况-简化数据

    @Field("Result")
    private String result;                             // 诊断结果

    @Field("SV")
    private String sv;                                  // SV

    @Field("CO")
    private String co;                                  // CO

    @Field("HOV")
    private String hov;                                 // HOV

    @Field("CMBV")
    private String cmbv;                                // CMBV

    @Field("TPR")
    private String tpr;                                 // TPR

    @Field("PAWP")
    private String pawp;                                // PAWP

    @Field("N")
    private String n;                                   // N

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

}
