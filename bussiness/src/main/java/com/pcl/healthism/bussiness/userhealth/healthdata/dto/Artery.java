package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import lombok.Data;

import java.util.Base64;

@Data
// 宇峰动脉硬化
public class Artery {
    private double pwv;                             // 脉搏波传导速度
    private double asi;                             //动脉硬化指数
    private double svr;                             //外周阻力
    private double hr;                              //心率
    private double svyf;                            //每博心输出量
    private double coyf;                            //每分心输出量
    private double et;                              //左心室收缩时间
    private double sbp;                             //收缩压
    private double dbp;                             //舒张压
    private double avp;                             //平均压
    private double pp;                              //脉压
    private String result;                          //诊断结果
    private Base64 bmpPath;                        // 小波形图图片
    private Base64 reportPath;                     // 报告图片
    private String bmi;                             // 体重指数BMI
    private String arteryC;                         // 血管顺应性C
    private String asiRange;                        // 参考范围
    private String sbpRange;                        // 参考范围
    private String dbpRange;                        // 参考范围
    private String hrRange;                         // 参考范围
    private String ppRange;                         // 参考范围
}
