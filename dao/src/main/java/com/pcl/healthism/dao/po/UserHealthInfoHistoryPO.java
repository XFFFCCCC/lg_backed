package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class UserHealthInfoHistoryPO {
    private int id;             //自增ID
    private String userMobile;  //用户手机号
    private String userId;      //用户ID
    private String type;        //变更用户健康信息类型，例如：birthday，height，weight etc
    private String data;        //变更后的数据
    private long addTimestampMils;       //添加时间戳
}
