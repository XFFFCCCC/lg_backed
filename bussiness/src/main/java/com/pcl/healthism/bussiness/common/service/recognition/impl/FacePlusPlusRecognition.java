package com.pcl.healthism.bussiness.common.service.recognition.impl;

import com.pcl.healthism.bussiness.common.service.recognition.FaceRecognition;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import okhttp3.logging.HttpLoggingInterceptor;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 * face++ 人脸识别API
 */
@Service
@Slf4j
public class FacePlusPlusRecognition implements FaceRecognition {

    private static final String FACE_PLUS_PLUS_URL = "https://api-cn.faceplusplus.com/facepp/v3/detect";
    private OkHttpClient okClient;
    private Random random;


    private enum Keys {
        K0("dUJa6zcKd-uQn3ylGQCdX_J4L6cw0kWj", "YAnnQxK5SYrExOvmdl0FRk_yvb3yLJ7V"),
        K1("SL_ZLpGVOPb0VZvPGfnlYRqMrhWgr72p","_VScB2XJJYgMme3s6VWfQLObXNhyPSyH"),
        K3("vWEHV4psWdNif68kG_UDOwaSAqghru6b", "_zv6lh-Z1LPcqAGaparfAvGvbINKZgdT")
        ;

        Keys(String key, String secret) {
            this.key = key;
            this.secret = secret;
        }

        private String key;
        private String secret;
    }

    @PostConstruct
    private void init() {
        random = new Random();
         okClient = new OkHttpClient.Builder()
                .addInterceptor(new HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BASIC))
                .connectTimeout(20, TimeUnit.SECONDS)
                .callTimeout(60, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .retryOnConnectionFailure(true)
                .connectionPool(new ConnectionPool(10, 1, TimeUnit.MINUTES))
                .build();
    }

    @Override
    public String recognition(String imageBase64) {
        try {
            return okClient.newCall(buildRequest(imageBase64))
                    .execute()
                    .body()
                    .string();
        } catch (IOException e) {
            log.error("error", e);
        }
        return "";
    }

    private Request buildRequest(String imageBase64) {
        Keys[] keys = Keys.values();
        int id = random.nextInt(keys.length);

        FormBody body = new FormBody.Builder()
                .add("api_key", keys[id].key)
                .add("api_secret", keys[id].secret)
                .add("image_base64", imageBase64)
                .add("return_landmark", 1 + "")
                .add("return_attributes", "gender,age,headpose,eyestatus,mouthstatus,eyegaze")
                .build();
        return new Request.Builder()
                .url(FACE_PLUS_PLUS_URL)
                .post(body)
                .build();
    }
}
