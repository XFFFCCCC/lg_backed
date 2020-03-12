package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import lombok.Data;

@Data
// 视力筛查
public class Vision {
    private String environment;             // 环境（标高、标低、低亮）
    private double leftVision;              // 左眼视力
    private double rightVision;             // 右眼视力
    private double doubleVision;            // 双眼视力
    private String model;                    // 模式(左眼，右眼，双眼)
    private String visionRange;              // 参考范围
}
