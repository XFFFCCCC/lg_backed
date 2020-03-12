package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class EventLogPO {
    private long id;
    private String activity;
    private String userId;
    private long startTimestapMils;
    private long endTimestampMils;
    private long addTimestampMils;
}