package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 人体成分(脂肪)
public class Fat {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("FatRate")
    private String fatRate;              // 体脂占比

    @JsonProperty("Fat")
    private String fat;                  // 体脂肪量

    @JsonProperty("ExceptFat")
    private String exceptFat;           // 非脂肪量

    @JsonProperty("WaterRate")
    private String waterRate;           // 体水占比

    @JsonProperty("Water")
    private String water;               // 水含量

    @JsonProperty("Minerals")
    private String minerals;            // 矿物质

    @JsonProperty("Protein")
    private String protein;             // 蛋白质含量

    @JsonProperty("Fic")
    private String fic;                 // 细胞内液

    @JsonProperty("Foc")
    private String foc;                 // 细胞外液

    @JsonProperty("Muscle")
    private String muscle;              // 肌肉量

    @JsonProperty("FatAdjust")
    private String fatAdjust;           // 脂肪调节

    @JsonProperty("WeightAdjust")
    private String weightAdjust;        // 体重调节

    @JsonProperty("MuscleAdjust")
    private String muscleAdjust;        // 肌肉调节

    @JsonProperty("BasicMetabolism")
    private String basicMetabolism;     // 基础代谢

    @JsonProperty("Viscera")
    private String viscera;              // 内脏脂肪等级

    @JsonProperty("Bmc")
    private String bmc;                  // 骨骼量

    @JsonProperty("MuscleRate")
    private String muscleRate;          // 肌肉率

    @JsonProperty("QuganMuscle")
    private String quganMuscle;         // 躯干肌肉量

    @JsonProperty("QuganFat")
    private String quganFat;            // 躯干脂肪量

    @JsonProperty("ZuotuiMuscle")
    private String zuotuiMuscle;        // 左腿肌肉量

    @JsonProperty("ZuobiMuscle")
    private String zuobiMuscle;         // 左臂肌肉量

    @JsonProperty("YoubiMuscle")
    private String youbiMuscle;         // 右臂肌肉量

    @JsonProperty("YoutuiMuscle")
    private String youtuiMuscle;        // 右腿肌肉量

    @JsonProperty("ZuobiFat")
    private String zuobiFat;            // 左臂脂肪量

    @JsonProperty("ZuotuiFat")
    private String zuotuiFat;           // 左腿脂肪量

    @JsonProperty("YoubiFat")
    private String youbiFat;            // 右臂脂肪量

    @JsonProperty("YoutuiFat")
    private String youtuiFat;           // 右腿脂肪量

    @JsonProperty("Result")
    private String result;              // 结论(-1、稍瘦，0、标准，1、超重，2、肥胖)

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judge;

}
