package com.pcl.healthism.bussiness.manager.dto;

import java.util.ArrayList;
import java.util.List;

public class UserEatenLog {
    private List<UserEatenLog.EatenLog> userEatenLogs;

    public UserEatenLog() {
        this.userEatenLogs = new ArrayList<>();
    }

    public List<UserEatenLog.EatenLog> getUserMessages() {
        return userEatenLogs;
    }

    public void addMessage(String sender, int type, long timestamp, long messageId, boolean reply,int logId,String foodName,int weight,int preferenceStar) {
        userEatenLogs.add(new UserEatenLog.EatenLog(sender, type, timestamp, messageId, reply,logId,foodName,weight,preferenceStar));
    }

    public void sort() {
        userEatenLogs.sort((l ,r) -> (int)(l.timestamp - r.timestamp));
    }

    private static class EatenLog {
        private String sender;
        private int type;
        private long timestamp;
        private long messageId;
        private boolean reply;
        private int logId;
        private String foodName; //食物名字
        private int weight;   //重量，单位：克
        private int preferenceStar; //评分星级，【1-5】


        EatenLog(String sender, int type, long timestamp, long messageId, boolean reply, int logId, String foodName, int weight, int preferenceStar) {
            this.sender = sender;
            this.type = type;
            this.timestamp = timestamp;
            this.messageId = messageId;
            this.reply = reply;
            this.logId = logId;
            this.foodName = foodName;
            this.weight = weight;
            this.preferenceStar = preferenceStar;
        }

        public void setSender(String sender) {
            this.sender = sender;
        }

        public void setType(int type) {
            this.type = type;
        }

        public void setTimestamp(long timestamp) {
            this.timestamp = timestamp;
        }

        public int getLogId() {
            return logId;
        }

        public void setLogId(int logId) {
            this.logId = logId;
        }

        public String getFoodName() {
            return foodName;
        }

        public void setFoodName(String foodName) {
            this.foodName = foodName;
        }

        public int getWeight() {
            return weight;
        }

        public void setWeight(int weight) {
            this.weight = weight;
        }

        public int getPreferenceStar() {
            return preferenceStar;
        }

        public void setPreferenceStar(int preferenceStar) {
            this.preferenceStar = preferenceStar;
        }

        public boolean isReply() {
            return reply;
        }

        public String getSender() {
            return sender;
        }

        public long getTimestamp() {
            return timestamp;
        }

        public long getMessageId() {
            return messageId;
        }

        public int getType() {
            return type;
        }

    }
}
