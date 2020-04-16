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

    public void addUser(String userId, String name, int messageCount, String headImage) {
        this.users.add(new UserItem(userId, name, messageCount, headImage));
    }

    private static class UserItem {
        private String userId;
        private String userName;
        private int messageCount;
        private String headImage;

        UserItem(String userId, String userName, int messageCount, String headImage) {
            this.userId = userId;
            this.userName = userName;
            this.messageCount = messageCount;
            this.headImage = headImage;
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

        public String getHeadImage() {
            return headImage;
        }
    }
}