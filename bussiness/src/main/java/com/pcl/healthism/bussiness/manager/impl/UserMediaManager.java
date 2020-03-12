package com.pcl.healthism.bussiness.manager.impl;

import com.pcl.healthism.bussiness.common.tools.FfmpegTool;
import com.pcl.healthism.bussiness.common.tools.FileTool;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.concurrent.atomic.AtomicInteger;

@Service
class UserMediaManager {

    private String userDir;
    private String baseFoodMediaPath;
    private String tempFoodMediaPath;
    private AtomicInteger counter = new AtomicInteger(0);

    @PostConstruct
    private void init() {
        userDir = System.getProperty("user.dir").replace("\\","/");
        baseFoodMediaPath = userDir + "/data/static/";
        tempFoodMediaPath = userDir + "/temp/";

        FileTool.createDir(baseFoodMediaPath);
        FileTool.createDir(tempFoodMediaPath);
    }

    /**
     * 保存多媒体文件，并且返回本地保存的媒体文件路径
     */
    public String saveAndGet(String mediaUrl, int type ){
        String newFileName = newFileName();
        String targetFileName = baseFoodMediaPath + newFileName;
        if (type == 2) { //语音需要转mp3存储
            String tempFile = tempFoodMediaPath + newFileName;
            FileTool.urlToFile(mediaUrl, tempFile);
            FfmpegTool.wavToMp3(tempFile, targetFileName);
            FileTool.delete(tempFile);
        } else if (type == 3){
            FileTool.urlToFile(mediaUrl, targetFileName);
        }
        return targetFileName;
    }

    private String newFileName() {
        int number = counter.addAndGet(1);
        return System.currentTimeMillis() + "_" + number;
    }

}
