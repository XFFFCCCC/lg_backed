package com.pcl.healthism.web.service;

import com.pcl.healthism.bussiness.common.service.recognition.FoodImageRecResult;
import com.pcl.healthism.bussiness.common.service.recognition.FoodImageRecognition;
import com.pcl.healthism.bussiness.common.service.recognition.VoiceRecognition;
import com.pcl.healthism.web.RobotApplication;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.concurrent.Future;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = RobotApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class BaiduRecTests {

    private static Logger logger = LoggerFactory.getLogger(BaiduRecTests.class);

    @Autowired
    private FoodImageRecognition foodImageRecognition;

    @Autowired
    private VoiceRecognition voiceRecognition;

    @Test
    public void testRecImage() throws Exception {
        Future<FoodImageRecResult> recResult = foodImageRecognition.asyncRecognition("src/test/resources/apple.jpeg");
        logger.info("result={}", recResult.get());
    }

    @Test
    public void testRecVoice() throws Exception {
        Future<String> text = voiceRecognition.asyncRecongnition("src/test/resources/test.pcm");
        logger.info("result={}", text.get());
    }


}
