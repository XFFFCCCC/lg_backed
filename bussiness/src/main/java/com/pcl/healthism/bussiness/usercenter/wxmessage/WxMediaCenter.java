package com.pcl.healthism.bussiness.usercenter.wxmessage;

import com.pcl.healthism.bussiness.common.service.storage.StorageService;
import com.pcl.healthism.bussiness.common.tools.FfmpegTool;
import com.pcl.healthism.bussiness.common.tools.FileTool;
import com.pcl.healthism.bussiness.wxmp.callback.entitys.WxMessage;
import com.pcl.healthism.bussiness.wxmp.common.service.WxMediaDownloadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.File;

@Service
@RequiredArgsConstructor
public class WxMediaCenter {

    private final WxMediaDownloadService downloadService;
    private final StorageService storageService;
    private String tempDir;

    @PostConstruct
    private void init() {
        String userDir = System.getProperty("user.dir").replace("\\","/");
        tempDir = userDir + "/wx/temp/";
        FileTool.createDir(tempDir);
    }

    /**
     * 返回存储的资源https的URL
     * 注：微信语音会自动转换为mp3格式存储
     */
    public String save(WxMessage message) {
        if (message.getMessageType().equals(WxMessage.Type.IMAGE)) {
            return saveImage(message);
        } else if (message.getMessageType().equals(WxMessage.Type.VOICE)) {
            return saveVoice(message);
        }
        return "";
    }

    private String saveImage(WxMessage message) {
        File file = downloadService.download(message.getMediaId());
        String key = storageService.put(file.getPath(), ".jpg");
        FileTool.delete(file.getPath());
        return keyToUrl(key);
    }

    private String saveVoice(WxMessage message) {
        File file = downloadService.download(message.getMediaId());
        String tempPath = tempDir + message.getMediaId() + System.currentTimeMillis();
        FfmpegTool.wavToMp3(file.getPath(), tempPath);
        String key =  storageService.put(tempPath, ".mp3");
        FileTool.delete(file.getPath());
        FileTool.delete(tempPath);
        return keyToUrl(key);
    }

    private String keyToUrl(String key) {
        return "https://health.pcl.ac.cn/media/hospital/" + storageService.getPath(key);
    }
}
