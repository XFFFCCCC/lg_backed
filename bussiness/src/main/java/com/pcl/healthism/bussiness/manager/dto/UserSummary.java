package com.pcl.healthism.bussiness.manager.dto;

import java.util.ArrayList;
import java.util.List;

public class UserSummary {

    private final List<Item> summary;

    public UserSummary() {
        summary = new ArrayList<>();
    }

    public List<Item> getSummary() {
        return summary;
    }

    public void addItem(String date, String url) {
        summary.add(new Item(date, url));
    }

    private static class Item {
        private String date;
        private String url;

        Item(String date, String url) {
            this.date = date;
            this.url = url;
        }

        public String getDate() {
            return date;
        }

        public String getUrl() {
            return url;
        }
    }
}
