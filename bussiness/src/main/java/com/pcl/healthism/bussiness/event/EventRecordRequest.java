package com.pcl.healthism.bussiness.event;

import lombok.Data;

import java.util.List;

@Data
public class EventRecordRequest {

    private String openId;
    private List<Item> activitys;

    @Data
    public static class Item {
        private String activity;
        private long startTime;
        private long endTime;
    }
}
