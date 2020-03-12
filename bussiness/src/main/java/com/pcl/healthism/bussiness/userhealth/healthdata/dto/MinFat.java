package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
public class MinFat {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("Height")
    private String height;                          // 身高

    @JsonProperty("Weight")
    private String weight;                          // 体重

    @JsonProperty("FatRate")
    private String fatRate;                         // 体脂肪率

    @JsonProperty("BasicMetabolism")
    private String basicMetabolism;                // 基础代谢

    @JsonProperty("Bmi")
    private String bmi;                             // BMI

    @JsonProperty("Physique")
    private String physique;                        // 体质指数：1、偏低，2、标准,3、偏高，4、高

    @JsonProperty("Shape")
    private String shape;                           // 体型：1、消瘦，2、标准，3、隐藏性肥胖，4、肌肉型肥胖/健壮，5、肥胖

    @JsonProperty("Result")
    private String result;                          // 结论：-1、消瘦，0、正常，1、超重，2、肥胖

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judge;
}
