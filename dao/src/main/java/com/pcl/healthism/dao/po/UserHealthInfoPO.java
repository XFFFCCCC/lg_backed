package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class UserHealthInfoPO {
    private int id;
    private String userId;         //用户ID，IM分配的，唯一键
    private String userMobile;     //用户手机号
    private long birthTimestampSecs;       //出生年，月，日,unix时间戳：秒
    private int height;            //身高 单位厘米
    private double weight;         // 体重，单位kg
    private double heat;           // 体温
    private int sex;               //性别：1 男，2 女
    private int step;               //步数
    private double bloodGlucose;   //血糖 水平
    private int physiqueId;        //体质ID
    private String interventionPrograms = "";   //逗号隔开的干预方案ID
    private long addTimestampMils;        //添加时间戳
    private long modTimestampMils;        //修改时间戳
}
