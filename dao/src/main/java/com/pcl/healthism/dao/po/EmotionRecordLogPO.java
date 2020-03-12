package com.pcl.healthism.dao.po;

import lombok.Data;


@Data
public class EmotionRecordLogPO {

    private int log_id;
    private long logTimestamp;  // 记录的时间戳
    private long messageId;     //消息Id
    private String userId;      // 用户账号
    private String userMobile;  // 用户手机号
    private double latitude;    //纬度
    private double longitude;   //经度
    private String audioUrl;
    private String emotion;     //离散情感
    private String valence;
    private String arousal;

    private String status;

    private String q1 = "0";
    private String q2 = "0";
    private String q3 = "0";
    private String q4 = "0";
    private String q5 = "0";
    private String q6 = "0";
    private String q7 = "0";
    private String q8 = "0";
    private String q9 = "0";
    private String q10 = "0";



    public void setMessageId(long messageId) {
        this.messageId = messageId;
    }

    public void setTimestamp(long logTimestamp) {
        this.logTimestamp = logTimestamp;
    }
    public void setUserId(String userId) { this.userId = userId; }
    public void setUserMobile(String userMobile) {
        this.userMobile = userMobile;
    }
    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setUrl(String url) {
        this.audioUrl = url;
    }
    public void setEmotion(String emotion) {
        this.emotion = emotion;
    }
    public void setValence(String valence) {
        this.valence = valence;
    }
    public void setArousal(String arousal) {
        this.arousal = arousal;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public int getLogId() { return this.log_id ; }
    public long getTimestamp() { return this.logTimestamp ; }
    public String getUserId() { return this.userId; }
    public String getUserMobile() {
        return this.userMobile;
    }
    public double getLongitude() {
        return this.longitude;
    }
    public double getLatitude() {
        return this.latitude;
    }

    public String getUrl() {
        return this.audioUrl;
    }
    public String getEmotion() {
        return this.emotion;
    }
    public String getValence() {
        return this.valence;
    }
    public String getArousal() {
        return this.arousal;
    }

    public String getStatus() {
        return this.status;
    }

    public String getQ1() {
        return this.q1;
    }
    public String getQ2() {
        return this.q2;
    }
    public String getQ3() {
        return this.q3;
    }
    public String getQ4() {
        return this.q4;
    }
    public String getQ5() {
        return this.q5;
    }
    public String getQ6() {
        return this.q6;
    }
    public String getQ7() {
        return this.q7;
    }
    public String getQ8() {
        return this.q8;
    }
    public String getQ9() {
        return this.q9;
    }
    public String getQ10() {
        return this.q10;
    }

    public void setQ1(String x) {

        this.q1 = x;
    }
    public void setQ2(String x) {
        this.q2 = x;
    }
    public void setQ3(String x) {
        this.q3 = x;
    }
    public void setQ4(String x) {
        this.q4 = x;
    }
    public void setQ5(String x) {
        this.q5 = x;
    }
    public void setQ6(String x) {
        this.q6 = x;
    }
    public void setQ7(String x) {
        this.q7 = x;
    }
    public void setQ8(String x) {
        this.q8 = x;
    }
    public void setQ9(String x) {
        this.q9 = x;
    }
    public void setQ10(String x) {
        this.q10 = x;
    }





}
