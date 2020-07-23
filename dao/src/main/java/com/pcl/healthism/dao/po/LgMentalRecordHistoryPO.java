package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class LgMentalRecordHistoryPO {
    private long id;
    private int surveyId;
    private String idCard;
    private String answerJson;            // 答题json
    private String scoreJson;             //各项体质得分json
    private long logTimestampMils;

    public LgMentalRecordHistoryPO() {
        idCard = "";
        scoreJson = "";
    }
}
