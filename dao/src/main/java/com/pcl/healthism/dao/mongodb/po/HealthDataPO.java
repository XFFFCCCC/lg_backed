package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Data
@Document(collection = "healthData")
public class HealthDataPO {

    @Id
    private String logId;

    private String id;

    @Field("MachineId")
    private String machineId;              // 机器编码

    @Field("UnitNo")
    private String unitNo;                 // 单位编号

    @Field("UnitName")
    private String unitName;               // 单位名称

    @Field("DoctorId")
    private String doctorId;               // 医生工号

    @Field("DoctorName")
    private String doctorName;             // 医生名称

    @Field("MacAddr")
    private String macAddr;                // 体检机物理网卡

    @Field("RecordNo")
    private String recordNo;               // 测量编号

    @Field("MeasureTime")
    private String measureTime;            // 测量时间

    @Field("LoginType")
    private String loginType;              // 登录方式用数值表示：身份证:  1，手机号：2，社保卡：3，条形码：4，IC卡：5，

    @Field("DeviceType")
    private String deviceType;             // 设备型号

    @Field("ReportURL")
    private String reportURL;

    private String content;

    private String source;

    Member member ;                         // 用户信息

    Height height ;                         // 身高体重

    Fat fat;                                // 人体成分（脂肪）

    @Field("min_fat")
    MinFat minFat;                          // 人体成分（脂肪）

    @Field("blood_pressure")
    BloodPressure bloodPressure;           // 血压

    @Field("blood_oxygen")
    BloodOxygen bloodOxygen;               // 血氧

    Ecg ecg;                                // 单导心电

    @Field("p_e_ecg")
    PEEcg peEcg;                            // 12导心电

    Temperature temperature;               // 体温

    Whr whr;                                // 腰臀比

    @Field("blood_sugar")
    BloodSugar bloodSugar;                 // 血糖

    @Field("comprehensive_data")
    ComprehensiveData comprehensiveData;   //手环融合数据

    @Field("uric_acid")
    Ua ua;                                  // 血尿酸

    Chol chol;                              // 总胆固醇

    @Field("blood_fat")
    BloodFat bloodFat;                      // 血脂

    Cardiovascular cardiovascular;         // 心血管

    @Field("b_m_d")
    BMD bmd;                                // 骨密度

    Hb hb;                                  // 血红蛋白

    Alcohol alcohol;                        // 酒精浓度

    Lung lung;                               // 肺活量

    Urinalysis urinalysis;                  // 尿液分析

    @Field("heart_rate")
    List<HeartRate> heartRate;

    @Field("MicAetery")
    MicAetery micAetery;                    // 迈克大夫动脉硬化

    @Field("Vision")
    Vision vision;                          // 视力筛查

    @Field("ArteryAve")
    ArteryAve arteryAve;                    // 兆和动脉硬化

    @Field("Artery")
    Artery artery;                          // 宇峰动脉硬化
}
