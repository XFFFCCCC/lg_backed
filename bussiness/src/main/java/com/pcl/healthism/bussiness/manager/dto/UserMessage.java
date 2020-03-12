package com.pcl.healthism.bussiness.manager.dto;

import java.util.ArrayList;
import java.util.List;

public class UserMessage {

    private List<Message> userMessages;

    public UserMessage() {
        this.userMessages = new ArrayList<>();
    }

    public List<Message> getUserMessages() {
        return userMessages;
    }

    public void addMessage(String sender, int type, String text, String url, long timestamp, long messageId, boolean reply) {
        userMessages.add(new Message(sender, type, text, url, timestamp, messageId, reply));
    }

    public void sort() {
        userMessages.sort((l ,r) -> (int)(l.timestamp - r.timestamp));
    }

    private static class Message {
        private String sender;
        private int type;
        private String text;
        private String url;
        private long timestamp;
        private long messageId;
        private boolean reply;

        Message(String sender, int type, String text, String url, long timestamp, long messageId, boolean reply) {
            this.sender = sender;
            this.type = type;
            this.text = text;
            this.url = url;
            this.timestamp = timestamp;
            this.messageId = messageId;
            this.reply = reply;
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

        public String getText() {
            return text;
        }

        public String getUrl() {
            return url;
        }
    }
}
