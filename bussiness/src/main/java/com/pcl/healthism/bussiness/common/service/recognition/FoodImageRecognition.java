package com.pcl.healthism.bussiness.common.service.recognition;

import java.util.concurrent.Future;

public interface FoodImageRecognition {

    /**
     * 识别图片包含的食物
     * @param imageFilePath 图片资源url
     */
    Future<FoodImageRecResult> asyncRecognition(String imageFilePath);

}
