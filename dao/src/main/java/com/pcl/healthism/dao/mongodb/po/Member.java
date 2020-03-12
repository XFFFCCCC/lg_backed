package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Base64;

@Data
public class Member {

    private String id;

    @Field("health_id")
    private String healthId;

    @Field("Name")
    private String name;                //姓名

    @Field("Mobile")
    private String mobile;              //手机号

    @Field("IdCode")
    private String idCode;              //身份证号

    @Field("Age")
    private String age;                 //年龄

    @Field("Sex")
    private String sex;                 //性别(男：1 女：0)

    @Field("Address")
    private String address;             //地址

    @Field("Birthday")
    private String birthday;            //生日

    @Field("UserIcon")
    private Base64 userIcon;            //身份证头像图片

    @Field("Nation")
    private String nation;              //民族

    @Field("StartDate")
    private String startDate;           //身份证发证时间

    @Field("EndDate")
    private String endDate;             //身份证有效时间

    @Field("Department")
    private String department;          //身份证签发机关

    @Field("BarCode")
    private String barCode;             //条形码

    @Field("IcCode")
    private String icCode;              //IC卡

    @Field("SocialCode")
    private String socialCode;          //社保卡

    @Field("UserID")
    private String userID;              //用户编号

    @Field("created_at")
    private String createdAt;

    @Field("idcodes")
    private String idCodes;

    private String mobiles;
}
