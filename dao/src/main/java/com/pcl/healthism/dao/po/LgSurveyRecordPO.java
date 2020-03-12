package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class LgSurveyRecordPO {
    private long id;
    private int surveyId;
    private String openId;
    private String name;
    private String mobile;
    private String idCard;
    private long logTimestampMils;
    private String physique;              //体质结果
    private String scoreJson;             //各项体质得分json
    private long addTimestampMils;        //添加时间戳
    private long modTimestampMils;        //修改时间戳

    public LgSurveyRecordPO() {
        openId = "";
        name = "";
        mobile = "";
        idCard = "";
        physique = "";
        scoreJson = "";
    }
}
