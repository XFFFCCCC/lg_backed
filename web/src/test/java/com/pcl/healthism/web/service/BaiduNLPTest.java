package com.pcl.healthism.web.service;

import com.pcl.healthism.bussiness.common.service.recognition.NaturalLanguageProcessing;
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
public class BaiduNLPTest {

    private static Logger logger = LoggerFactory.getLogger(BaiduNLPTest.class);

    @Autowired
    private NaturalLanguageProcessing naturalLanguageProcessing;

    @Test
    public void testParse() throws Exception {
        Future<NaturalLanguageProcessing.DependencyTree> parseResult = naturalLanguageProcessing.asyncDependencyParsing("我吃了500克红烧肉，五星");
        logger.info("result={}", parseResult.get().toString());
    }

    @Test
    public void testCorrection() throws Exception {
        Future<String> correctionResult = naturalLanguageProcessing.asyncErrorCorrection("我吃了红绕肉，五星");
        logger.info("result={}", correctionResult.get());
    }
}
