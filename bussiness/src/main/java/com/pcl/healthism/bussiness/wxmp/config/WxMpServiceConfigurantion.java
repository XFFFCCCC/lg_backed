package com.pcl.healthism.bussiness.wxmp.config;

import lombok.AllArgsConstructor;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.api.impl.WxMpServiceImpl;
import me.chanjar.weixin.mp.config.impl.WxMpDefaultConfigImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.File;
import java.util.Collections;

@Configuration
@AllArgsConstructor
public class WxMpServiceConfigurantion {

    private final WxMpProperties properties;

    @Bean
    public WxMpService wxMpService() {
        WxMpService service = new WxMpServiceImpl();
        WxMpDefaultConfigImpl configStorage = new WxMpDefaultConfigImpl();
        configStorage.setAppId(properties.getAppId());
        configStorage.setSecret(properties.getSecret());
        configStorage.setToken(properties.getToken());
        configStorage.setAesKey(properties.getAesKey());
        String userDir = System.getProperty("user.dir").replace("\\","/");
        configStorage.setTmpDirFile(new File(userDir + "/temp"));
        service.setMultiConfigStorages(Collections.singletonMap(properties.getAppId(), configStorage));
        return service;
    }
}
