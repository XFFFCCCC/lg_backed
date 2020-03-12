package com.pcl.healthism.bussiness.food;

import com.pcl.healthism.bussiness.common.tools.FileTool;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class FoodMediaManager {

    private MetaInfo imageMedia;
    private MetaInfo audioMedia;
    private MetaInfo videoMedia;

    @PostConstruct
    private void init() {
        final String userDir = System.getProperty("user.dir").replace("\\","/");
        String baseFoodMediaPath = userDir + "/data/food_media/";
        imageMedia = new MetaInfo(baseFoodMediaPath + "images/");
        audioMedia = new MetaInfo(baseFoodMediaPath + "audios/");
        videoMedia = new MetaInfo(baseFoodMediaPath + "videos/");
    }

    /**
     * 保存多媒体文件，并且返回本地保存的媒体文件路径
     */
    public String saveAndGet(String mediaUrl, FoodMessage.MessageType type ){
        String targetPath = "";
        switch (type) {
            case IMAGE:
                targetPath = imageMedia.newFilePath();
                break;
            case VIDEO:
                targetPath = videoMedia.newFilePath();
                break;
            case VOICE:
                targetPath = audioMedia.newFilePath();
                break;
                default:
                    throw new IllegalArgumentException("message type shoule be Image, video or voice");
        }
        FileTool.urlToFile(mediaUrl, targetPath);
        return targetPath;
    }

    private static class MetaInfo {
        private AtomicInteger counter = new AtomicInteger(0);
        private String directory;

        MetaInfo(String directory) {
            this.directory = directory.replace('\\', '/');
            if (!this.directory.endsWith("/")) {
                this.directory = this.directory + '/';
            }
            FileTool.createDir(this.directory);
        }

        String newFilePath() {
            int number = counter.addAndGet(1);
            return directory + System.currentTimeMillis() + "_" + number;
        }
    }
}
