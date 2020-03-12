package com.pcl.healthism.web.service;

import com.pcl.healthism.bussiness.common.service.recognition.FaceRecognition;
import com.pcl.healthism.web.BaseTest;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.Base64;

public class FaceRecognitionTest extends BaseTest {

    @Autowired
    FaceRecognition faceRecognition;

    @Test
    public void testRec() {
        byte[]data = readFile("/Users/lyk/workspace/face.png");
        String base64 = Base64.getEncoder().encodeToString(data);
        logger.info("result:{}", faceRecognition.recognition(base64));
    }

    private static byte[]readFile(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            return null;
        }
        byte[] chunk = new byte[1024];
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try {
            FileInputStream in = new FileInputStream(file);
            int len = 0;
            while ((len = in.read(chunk)) > 0) {
                bos.write(chunk, 0, len);
            }
            in.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bos.toByteArray();
    }
}
