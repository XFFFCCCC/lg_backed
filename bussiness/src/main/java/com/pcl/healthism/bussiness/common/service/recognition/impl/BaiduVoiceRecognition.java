package com.pcl.healthism.bussiness.common.service.recognition.impl;

import com.baidu.aip.speech.AipSpeech;
import com.pcl.healthism.bussiness.common.service.recognition.VoiceRecognition;
import com.pcl.healthism.bussiness.common.tools.FfmpegTool;
import com.pcl.healthism.bussiness.common.tools.FileTool;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class BaiduVoiceRecognition implements VoiceRecognition {
    private static final String APP_ID = "16776427";
    private static final String API_KEY = "fAkrRzZAyddfdXDcd8iqFXGc";
    private static final String SECRET_KEY = "Do0nWNeHD6CKFkpfQ85H4tGKdIL4BhFN";

    private AipSpeech aipSpeech;
    private ExecutorService executorService = Executors.newFixedThreadPool(4);
    private static final String TEMP_AUDIO_DIR = "/temp/voice/";
    private AtomicInteger counter = new AtomicInteger(0);
    private String voiceTempDir;

    private static final Logger logger = LoggerFactory.getLogger(BaiduVoiceRecognition.class);

    @PostConstruct
    private void init() {
        aipSpeech = new AipSpeech(APP_ID, API_KEY, SECRET_KEY);
        // 可选：设置网络连接参数
        aipSpeech.setConnectionTimeoutInMillis(2000);
        aipSpeech.setSocketTimeoutInMillis(60000);
        voiceTempDir = System.getProperty("user.dir").replace("\\","/") + TEMP_AUDIO_DIR;
        FileTool.createDir(voiceTempDir);
    }

    private String recognition(String audioFilePath) {
        //转化音频码率到16K，百度语音识别开放API要求
        int number = counter.addAndGet(1);
        String targetPath = buildTempPath(number, audioFilePath);
        FfmpegTool.normalRate(audioFilePath, targetPath);

        //调用百度API识别语音文本
        JSONObject object = aipSpeech.asr(targetPath, "pcm", 16000, null);
        logger.info("result={}", object);
        if (object.getString("err_msg").equals("success.")) {
            return object.getJSONArray("result").getString(0);
        }
        throw new IllegalStateException(String.format("baidu api recognition audio failed,err_msg=%s",
                object.getString("err_msg")));
    }

    private String buildTempPath(int number, String audioFilePath) {
        return voiceTempDir + System.currentTimeMillis() + "_" + number + ".pcm";
    }

    @Override
    public Future<String> asyncRecongnition(String audioFilePath) {
        return executorService.submit(() -> recognition(audioFilePath));
    }
}
