package com.pcl.healthism.bussiness.manager.dto;

import java.util.ArrayList;
import java.util.List;

public class UserList {

    private List<UserItem> users;

    public UserList() {
        this.users = new ArrayList<>();
    }

    public List<UserItem> getUsers() {
        return users;
    }

    public void addUser(String userId, String name, int messageCount) {
        this.users.add(new UserItem(userId, name, messageCount));
    }

    private static class UserItem {
        private String userId;
        private String userName;
        private int messageCount;

        UserItem(String userId, String userName, int messageCount) {
            this.userId = userId;
            this.userName = userName;
            this.messageCount = messageCount;
        }

        public String getUserId() {
            return userId;
        }

        public String getUserName() {
            return userName;
        }

        public int getMessageCount() {
            return messageCount;
        }
    }
}