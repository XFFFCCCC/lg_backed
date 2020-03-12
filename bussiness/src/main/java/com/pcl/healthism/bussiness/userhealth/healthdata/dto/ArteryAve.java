package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 兆和动脉硬化
public class ArteryAve {
    @JsonProperty("SBP")
    @Field("SBP")
    private int sbp;                    // 最大血压  收缩压

    @JsonProperty("DBP")
    @Field("DBP")
    private int dbp;                    // 最小血压 舒张压

    @JsonProperty("Pulse")
    @Field("Pulse")
    private int pulse;                  // 脉博，心率

    @JsonProperty("AVI")
    @Field("AVI")
    private int avi;                    // 中心动脉硬度指标

    @JsonProperty("API")
    @Field("API")
    private int api;                    // 上臂动脉硬度指标

    @JsonProperty("CSBP")
    @Field("CSBP")
    private int csbp;                   // 中心动脉血压值

    @JsonProperty("CAPP")
    @Field("CAPP")
    private int capp;                   // 中心动脉脉压值

    @JsonProperty("SBPRange")
    @Field("SBPRange")
    private String sbpRange;            // 参考范围

    @JsonProperty("DBPRange")
    @Field("DBPRange")
    private String dbpRange;            // 参考范围

    @JsonProperty("PulseRange")
    @Field("PulseRange")
    private String pulseRange;          // 参考范围

    @JsonProperty("AVIRange")
    @Field("AVIRange")
    private String aviRange;            // 参考范围

    @JsonProperty("APIRange")
    @Field("APIRange")
    private String apiRange;            // 参考范围

    @JsonProperty("CSBPRange")
    @Field("CSBPRange")
    private String csbpRange;           // 参考范围

    @JsonProperty("CAPPRange")
    @Field("CAPPRange")
    private String cappRange;           // 参考范围
}
