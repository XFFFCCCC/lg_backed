package com.pcl.healthism.bussiness.food;

import com.pcl.healthism.bussiness.common.service.user.User;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class FoodMessage {
    private User user;
    private String content;
    private double latitude;
    private double longitude;
    private MessageType messageType;
    private String mediaUrl;

    public String getUserId() {
        return user.getUserId();
    }

    public String getUserMobile() {
        return user.getMobile();
    }

    public enum MessageType {
        TEXT(1),
        VOICE(2),
        IMAGE(3),
        VIDEO(6),
        UNKNOWN(99);

        private int code;
        private static Map<Integer, MessageType> typeMap;
        static {
            typeMap = new HashMap<>();
            for (MessageType item : values()) {
                typeMap.put(item.code, item);
            }
        }

        MessageType(int code) {
            this.code = code;
        }

        public int getCode() {
            return code;
        }

        public boolean isValidChat() {
            return this == TEXT || this == VOICE || this == IMAGE;
        }

        public static MessageType from(int code) {
            return typeMap.getOrDefault(code, MessageType.UNKNOWN);
        }

    }
}
