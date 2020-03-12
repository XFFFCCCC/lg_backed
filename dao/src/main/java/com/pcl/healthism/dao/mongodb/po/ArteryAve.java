package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 兆和动脉硬化
public class ArteryAve {
    @Field("SBP")
    private int sbp;                    // 最大血压  收缩压

    @Field("DBP")
    private int dbp;                    // 最小血压 舒张压

    @Field("Pulse")
    private int pulse;                  // 脉博，心率

    @Field("AVI")
    private int avi;                    // 中心动脉硬度指标

    @Field("API")
    private int api;                    // 上臂动脉硬度指标

    @Field("CSBP")
    private int csbp;                   // 中心动脉血压值

    @Field("CAPP")
    private int capp;                   // 中心动脉脉压值

    @Field("SBPRange")
    private String sbpRange;            // 参考范围

    @Field("DBPRange")
    private String dbpRange;            // 参考范围

    @Field("PulseRange")
    private String pulseRange;          // 参考范围

    @Field("AVIRange")
    private String aviRange;            // 参考范围

    @Field("APIRange")
    private String apiRange;            // 参考范围

    @Field("CSBPRange")
    private String csbpRange;           // 参考范围

    @Field("CAPPRange")
    private String cappRange;           // 参考范围
}
