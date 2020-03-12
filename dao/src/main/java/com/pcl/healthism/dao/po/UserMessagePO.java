package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class UserMessagePO {
    private long id;                // 消息自增ID
    private String userId;          // 用户ID
    private String userMobile;      // 用户手机号
    private int client;             //消息客户端来源，0 app， 1微信公众号，2小程序
    private int type;               // 食物记录类型，1：文本 2：语音 3：图像
    private String text;            // 文本
    private String url;             // url
    private double latitude;        //纬度
    private double longitude;       //经度
    private int hasReplied;         //消息是否被回复了
    private int status;             // 是否被删除，0否，1删除
    private long addTimestampMils;        //添加时间戳
    private long modTimestampMils;        //修改时间戳

}
