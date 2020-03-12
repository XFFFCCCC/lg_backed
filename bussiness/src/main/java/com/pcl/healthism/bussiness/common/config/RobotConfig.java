package com.pcl.healthism.bussiness.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Data
@Configuration
@ConfigurationProperties(prefix = "robot")
@PropertySource(value = "file:config/robot.properties")
public class RobotConfig {
    private String imUrl;
    private String imSecret;
    private String imId;
    private String imName;
    private String ffmpeg;
    private String emotionServer;
    private String minioServer;
    private String minioKey;
    private String minioSecret;
    private String minioBucket;
    private String reportDir;
    private String domain;

}
