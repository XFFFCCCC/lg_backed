package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 身高体重
public class Height {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("Height")
    private String height;              // 身高

    @Field("Weight")
    private String weight;              // 体重

    @Field("BMI")
    private String bmi;                 // BMI

    @Field("IdealWeight")
    private String idealWeight;        // 理想体重

    @Field("Result")
    private String result;             // 结论(-1、消瘦，0、正常，1、超重，2、肥胖)

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judgeBmi;

    Judge judgeWeight;
}
