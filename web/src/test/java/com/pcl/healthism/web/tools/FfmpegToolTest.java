package com.pcl.healthism.web.tools;

import com.pcl.healthism.bussiness.common.tools.FfmpegTool;
import com.pcl.healthism.web.BaseTest;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

public class FfmpegToolTest extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(FfmpegToolTest.class);

    @Test
    public void testExtractAudio() {
        boolean result = FfmpegTool.extractAudio("/Users/lyk/Desktop/1566367441941297.mp4", "temp/11.wav");

    }


}
