package com.pcl.healthism.bussiness.common.service.recognition;

import java.util.concurrent.Future;

/***
 * 语音识别接口
 */
public interface VoiceRecognition {
    /**
     * 异步语音识别，返回识别后的文本
     */
    Future<String> asyncRecongnition(String audioFilePath);
}
