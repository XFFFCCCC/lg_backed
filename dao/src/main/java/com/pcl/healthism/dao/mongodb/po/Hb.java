package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 血红蛋白
public class Hb {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("Hb")
    private String hb;                  // 血红蛋白值

    @Field("Hct")
    private String hct;                 // 红细胞比容

    @Field("Result")
    private String result;              // 诊断结果(-1、血红蛋白偏低，0、正常，1血红蛋白偏高)

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;
}
