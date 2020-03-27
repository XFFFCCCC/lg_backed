package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class CdcAnswerPO {
    private long id;
    private int surveyId;
    private String openId;
    private String name;
    private String mobile;
    private String idCard;
    private String answer;
    private long timestamp;

    public CdcAnswerPO() {
        openId = "";
        name = "";
        mobile = "";
        idCard = "";
    }
}
