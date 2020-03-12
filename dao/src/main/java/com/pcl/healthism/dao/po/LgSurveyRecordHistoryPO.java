package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class LgSurveyRecordHistoryPO {
    private long id;
    private int surveyId;
    private String openId;
    private String name;
    private String mobile;
    private String idCard;
    private String answerJson;            // 答题json
    private String physique;              //体质结果
    private String scoreJson;             //各项体质得分json
    private long logTimestampMils;

    public LgSurveyRecordHistoryPO() {
        openId = "";
        name = "";
        mobile = "";
        idCard = "";
        physique = "";
        scoreJson = "";
    }
}
