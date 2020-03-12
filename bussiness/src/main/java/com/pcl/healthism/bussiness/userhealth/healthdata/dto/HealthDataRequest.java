package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;


@Data
public class HealthDataRequest {
    private String id;

    @JsonProperty("MachineId")
    private String machineId;              // 机器编码

    @JsonProperty("UnitNo")
    private String unitNo;                 // 单位编号

    @JsonProperty("UnitName")
    private String unitName;               // 单位名称

    @JsonProperty("DoctorId")
    private String doctorId;               // 医生工号

    @JsonProperty("DoctorName")
    private String doctorName;             // 医生名称

    @JsonProperty("MacAddr")
    private String macAddr;                // 体检机物理网卡

    @JsonProperty("RecordNo")
    private String recordNo;               // 测量编号

    @JsonProperty("MeasureTime")
    private String measureTime;            // 测量时间

    @JsonProperty("LoginType")
    private String loginType;              // 登录方式用数值表示：身份证:  1，手机号：2，社保卡：3，条形码：4，IC卡：5

    @JsonProperty("DeviceType")
    private String deviceType;             // 设备型号

    @JsonProperty("ReportURL")
    private String reportURL;

    private String content;

    private String source;

    Member member;                         // 用户信息

    Height height;                         // 身高体重

    Fat fat;                                // 人体成分（脂肪）

    @JsonProperty("min_fat")                // 人体成分（脂肪）
            MinFat minFat;

    @JsonProperty("blood_pressure")
    BloodPressure bloodPressure;           // 血压

    @JsonProperty("blood_oxygen")          // 血氧
    BloodOxygen bloodOxygen;                                  // 血氧

    Ecg ecg;                                // 单导心电

    @JsonProperty("p_e_ecg")
    PEEcg peEcg;                            // 12导心电

    Temperature temperature;               // 体温

    Whr whr;                                // 腰臀比

    @JsonProperty("blood_sugar")
    BloodSugar bloodSugar;                 // 血糖

    @JsonProperty("comprehensive_data")
    ComprehensiveData comprehensiveData;

    @JsonProperty("uric_acid")
    Ua ua;                                  // 血尿酸

    Chol chol;                              // 总胆固醇

    @JsonProperty("blood_fat")
    BloodFat bloodFat;                      // 血脂

    Cardiovascular cardiovascular;         // 心血管

    @JsonProperty("b_m_d")
    BMD bmd;                                // 骨密度

    Hb hb;                                  // 血红蛋白

    Alcohol alcohol;                        // 酒精浓度

    Lung lung;                               // 肺活量

    Urinalysis urinalysis;                  // 尿液分析

    @JsonProperty("heart_rate")
    List<HeartRate> heartRate;

    @JsonProperty("Vision")
    Vision vision;                          // 视力筛查

    @JsonProperty("MicAetery")
    MicAetery micAetery;                    // 迈克大夫动脉硬化

    @JsonProperty("ArteryAve")
    ArteryAve arteryAve;                    // 兆和动脉硬化

    @JsonProperty("Artery")
    Artery artery;                          // 宇峰动脉硬化
}
