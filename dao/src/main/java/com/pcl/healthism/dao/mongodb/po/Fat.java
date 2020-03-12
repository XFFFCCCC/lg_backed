package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 人体成分(脂肪)
public class Fat {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("FatRate")
    private String fatRate;              // 体脂占比

    @Field("Fat")
    private String fat;                  // 体脂肪量

    @Field("ExceptFat")
    private String exceptFat;           // 非脂肪量

    @Field("WaterRate")
    private String waterRate;           // 体水占比

    @Field("Water")
    private String water;               // 水含量

    @Field("Minerals")
    private String minerals;            // 矿物质

    @Field("Protein")
    private String protein;             // 蛋白质含量

    @Field("Fic")
    private String fic;                 // 细胞内液

    @Field("Foc")
    private String foc;                 // 细胞外液

    @Field("Muscle")
    private String muscle;              // 肌肉量

    @Field("FatAdjust")
    private String fatAdjust;           // 脂肪调节

    @Field("WeightAdjust")
    private String weightAdjust;        // 体重调节

    @Field("MuscleAdjust")
    private String muscleAdjust;        // 肌肉调节

    @Field("BasicMetabolism")
    private String basicMetabolism;     // 基础代谢

    @Field("Viscera")
    private String viscera;              // 内脏脂肪等级

    @Field("Bmc")
    private String bmc;                  // 骨骼量

    @Field("MuscleRate")
    private String muscleRate;          // 肌肉率

    @Field("QuganMuscle")
    private String quganMuscle;         // 躯干肌肉量

    @Field("QuganFat")
    private String quganFat;            // 躯干脂肪量

    @Field("ZuotuiMuscle")
    private String zuotuiMuscle;        // 左腿肌肉量

    @Field("ZuobiMuscle")
    private String zuobiMuscle;         // 左臂肌肉量

    @Field("YoubiMuscle")
    private String youbiMuscle;         // 右臂肌肉量

    @Field("YoutuiMuscle")
    private String youtuiMuscle;        // 右腿肌肉量

    @Field("ZuobiFat")
    private String zuobiFat;            // 左臂脂肪量

    @Field("ZuotuiFat")
    private String zuotuiFat;           // 左腿脂肪量

    @Field("YoubiFat")
    private String youbiFat;            // 右臂脂肪量

    @Field("YoutuiFat")
    private String youtuiFat;           // 右腿脂肪量

    @Field("Result")
    private String result;              // 结论(-1、稍瘦，0、标准，1、超重，2、肥胖)

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;

}
