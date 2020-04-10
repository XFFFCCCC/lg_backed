package com.pcl.healthism.bussiness.wxmp.callback.entitys;

import lombok.Data;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import org.springframework.beans.BeanUtils;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Data
public class WxMessage {
    private String content;
    private String toUser;
    private String fromUser;
    private String openId;
    private Type messageType;
    private String picUrl;
    private String mediaId;
    private Double latitude;
    private Double longitude;
    private String recognition;

    public static WxMessage from(WxMpXmlMessage sourceMessage) {
        WxMessage newMessage = new WxMessage();
        BeanUtils.copyProperties(sourceMessage, newMessage);
        newMessage.messageType = Type.from(sourceMessage.getMsgType());
        return newMessage;
    }

    public enum Type {
        TEXT("text"),
        IMAGE("image"),
        VOICE("voice"),
        SHORTVIDEO("shortvideo"),
        VIDEO("video"),
        NEWS("news"),
        MUSIC("music"),
        LOCATION("location"),
        LINK("link"),
        EVENT("event"),
        DEVICE_TEXT("device_text"),
        DEVICE_EVENT("device_event"),
        DEVICE_STATUS("device_status"),
        HARDWARE("hardware"),
        TRANSFER_CUSTOMER_SERVICE("transfer_customer_service"),
        UNKNOWN("$%^gjhg@$#")
        ;
        private String code;

        Type(String code) {
            this.code = code;
        }
        private static Map<String, Type> enumMap;

        static {
            enumMap = Stream.of(values()).collect(Collectors.toMap(l -> l.code, l -> l));
        }

        public String getCode() {
            return code;
        }

        public static Type from(String code) {
            return enumMap.getOrDefault(code, UNKNOWN);
        }


    }
}
