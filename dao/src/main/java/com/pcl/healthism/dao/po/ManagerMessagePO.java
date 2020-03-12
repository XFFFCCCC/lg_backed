package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class ManagerMessagePO {
    private int id;
    private String managerId = "manager";
    private String userId;
    private String text;
    private int status;                   // 0正常，1已删除
    private int posted;                    // 0未推送，1已推送
    private long addTimestampMils;        //添加时间戳
    private long modTimestampMils;        //修改时间戳
}
