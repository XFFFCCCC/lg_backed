package com.pcl.healthism.bussiness.wxmp.common.service;

import com.google.common.base.Strings;
import com.pcl.healthism.bussiness.common.service.user.User;
import com.pcl.healthism.bussiness.food.FoodMessage;
import com.pcl.healthism.bussiness.food.FoodService;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUser;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import org.springframework.stereotype.Service;

import java.io.File;

/**
 * 微信公众号食物记录消息服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WxFoodMessageService {

    private final FoodService foodService;
    private final WxUserService wxUserService;
    private final WxMpService wxMpService;
    private final WxMediaDownloadService downloadService;

    public void processText(WxMpXmlMessage message) {
        FoodMessage chatMessage = commonTransform(message);
        chatMessage.setMessageType(FoodMessage.MessageType.TEXT);
        foodService.processText(chatMessage);
    }

    public void processVoice(WxMpXmlMessage message) {
        File file = downloadService.download(message.getMediaId());
        if (file == null) {
            log.error("download voice media failed, mediaId;{}", message.getMediaId());
            return;
        }
        FoodMessage chatMessage = commonTransform(message);
        chatMessage.setMessageType(FoodMessage.MessageType.VOICE);
        chatMessage.setMediaUrl(file.getPath());
        if (!Strings.isNullOrEmpty(message.getRecognition())) {
            chatMessage.setContent(message.getRecognition());
        }
        foodService.processVoice(chatMessage);
    }


    public void processImage(WxMpXmlMessage message) {
        File file = downloadService.download(message.getMediaId());
        if (file == null) {
            return;
        }
        FoodMessage chatMessage = commonTransform(message);
        chatMessage.setMessageType(FoodMessage.MessageType.IMAGE);
        chatMessage.setMediaUrl(file.getPath());
        foodService.processImage(chatMessage);
    }

    private FoodMessage commonTransform(WxMpXmlMessage message) {
        FoodMessage chatMessage = new FoodMessage();
        chatMessage.setContent(message.getContent());
        if (message.getLatitude() != null) {
            chatMessage.setLatitude(message.getLatitude());
        }
        if (message.getLongitude() != null) {
            chatMessage.setLongitude(message.getLongitude());
        }

        //从weixin user服务获取
        WxUser wxUser = wxUserService.get(message.getFromUser());
        if (wxUser.emptyUser()) {
            throw new IllegalStateException("获取微信用户失败,user=" + message.getFromUser());
        }
        User user = new User(wxUser.getOpenId(), wxUser.getNickname(), wxUser.getUserMobile());
        chatMessage.setUser(user);
        return chatMessage;
    }
}
