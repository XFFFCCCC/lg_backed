package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class WxUserSessionPO {
    private long id;
    private String userId;           // userId
    private int state;               //状态
    private String data;             // session data，max 2048 bytes
    private double latitude;
    private double longitude;
    private long modTimestampMils;
}
