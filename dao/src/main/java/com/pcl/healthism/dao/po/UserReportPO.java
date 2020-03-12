package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class UserReportPO {
    private long id;
    private String userId;
    private int type;
    private int beginDate;
    private int endDate;
    private String reportUrl;
    private long modTimestampMils;
}
