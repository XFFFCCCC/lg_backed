package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 血脂
public class BloodFat {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("TChol")
    private String tChol;                // 总胆固醇

    @Field("HdlChol")
    private String hdlChol;              // 高密度蛋白

    @Field("Trig")
    private String trig;                 // 甘油三酯

    @Field("CalcLdl")
    private String calcLdl;             // 血脂比值

    @Field("TcHdl")
    private String tcHdl;               // 低密度蛋白

    @Field("Result")
    private String result;              // 结论(-1、低，0、正常，1、高)

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judgeTChol;

    Judge judgeTrig;

    Judge judgeCalcLdl;

    Judge judgeHdlChol;
}
