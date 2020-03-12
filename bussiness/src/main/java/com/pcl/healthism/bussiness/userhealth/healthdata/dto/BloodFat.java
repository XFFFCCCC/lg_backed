package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 血脂
public class BloodFat {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("TChol")
    private String tChol;                // 总胆固醇

    @JsonProperty("HdlChol")
    private String hdlChol;              // 高密度蛋白

    @JsonProperty("Trig")
    private String trig;                 // 甘油三酯

    @JsonProperty("CalcLdl")
    private String calcLdl;             // 血脂比值

    @JsonProperty("TcHdl")
    private String tcHdl;               // 低密度蛋白

    @JsonProperty("Result")
    private String result;              // 结论(-1、低，0、正常，1、高)

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judgeTChol;

    Judge judgeTrig;

    Judge judgeCalcLdl;

    Judge judgeHdlChol;
}
