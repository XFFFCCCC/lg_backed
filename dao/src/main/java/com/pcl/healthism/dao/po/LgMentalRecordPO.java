package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class LgMentalRecordPO {
    private long id;
    private int surveyId;
    private String idCard;
    private long logTimestampMils;
    private String scoreJson;             //各项体质得分json
    private long addTimestampMils;        //添加时间戳
    private long modTimestampMils;        //修改时间戳

    public LgMentalRecordPO() {
        idCard = "";
        scoreJson = "";
    }
}
