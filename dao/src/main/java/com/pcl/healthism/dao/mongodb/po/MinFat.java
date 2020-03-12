package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
public class MinFat {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("Height")
    private String height;                          // 身高

    @Field("Weight")
    private String weight;                          // 体重

    @Field("FatRate")
    private String fatRate;                         // 体脂肪率

    @Field("BasicMetabolism")
    private String basicMetabolism;                // 基础代谢

    @Field("Bmi")
    private String bmi;                             // BMI

    @Field("Physique")
    private String physique;                        // 体质指数：1、偏低，2、标准,3、偏高，4、高

    @Field("Shape")
    private String shape;                           // 体型：1、消瘦，2、标准，3、隐藏性肥胖，4、肌肉型肥胖/健壮，5、肥胖

    @Field("Result")
    private String result;                          // 结论：-1、消瘦，0、正常，1、超重，2、肥胖

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;
}
