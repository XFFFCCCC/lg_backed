package com.pcl.healthism.dao.po;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserPO {
    private long id;
    private String mobile;     //手机号，唯一键
    private String source;    // 用户来源
    private String name;      //名字
    private String nickName;    //昵称
    private int sex;          // 性别： 1 男 2，女， 0未知
    private LocalDateTime birthDay;  //出生日期时间
    private String idCard;     //身份证
    private String address;    //地址
    private int status;        // 0正常，1已删除, db层保留该字段
}
