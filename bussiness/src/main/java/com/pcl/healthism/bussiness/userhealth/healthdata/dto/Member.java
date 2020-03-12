package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Base64;

@Data
public class Member {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("Name")
    private String name;                //姓名

    @JsonProperty("Mobile")
    private String mobile;              //手机号

    @JsonProperty("IdCode")
    private String idCode;              //身份证号

    @JsonProperty("Age")
    private String age;                 //年龄

    @JsonProperty("Sex")
    private String sex;                 //性别(男：1 女：0)

    @JsonProperty("Address")
    private String address;             //地址

    @JsonProperty("Birthday")
    private String birthday;            //生日

    @JsonProperty("UserIcon")
    private Base64 userIcon;            //身份证头像图片

    @JsonProperty("Nation")
    private String nation;              //民族

    @JsonProperty("StartDate")
    private String startDate;           //身份证发证时间

    @JsonProperty("EndDate")
    private String endDate;             //身份证有效时间

    @JsonProperty("Department")
    private String department;          //身份证签发机关

    @JsonProperty("BarCode")
    private String barCode;             //条形码

    @JsonProperty("IcCode")
    private String icCode;              //IC卡

    @JsonProperty("SocialCode")
    private String socialCode;          //社保卡

    @JsonProperty("UserID")
    private String userID;              //用户编号

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("idcodes")
    private String idCodes;

    private String mobiles;

}
