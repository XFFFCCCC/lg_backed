package com.pcl.healthism.bussiness.emotion.chat;

import com.pcl.healthism.bussiness.wxmp.common.service.WxMediaDownloadService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.File;

/**
 * 微信公众号情绪记录消息服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WxEmotionMessageService {

    private final WxMediaDownloadService downloadService;
    private final MediaManager mediaManager;

    private Logger logger = LoggerFactory.getLogger(WxEmotionMessageService.class);


    public String processVoice(WxMpXmlMessage message) {
        File file = downloadService.download(message.getMediaId());
        if (file == null) {
            logger.error("download voice media failed, mediaId;{}", message.getMediaId());
            return null;
        }
        return mediaManager.saveAndGet(file.getPath(), 3);
    }

}
