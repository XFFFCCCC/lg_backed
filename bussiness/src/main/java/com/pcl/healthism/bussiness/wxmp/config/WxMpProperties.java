package com.pcl.healthism.bussiness.wxmp.config;

import com.pcl.healthism.bussiness.common.tools.JsonTool;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * wechat mp properties
 *
 * @author Binary Wang(https://github.com/binarywang)
 */
@Component
@Data
//@EnableConfigurationProperties(WxMpProperties.class)
@ConfigurationProperties(prefix = "wx.mp")
public class WxMpProperties {
    /**
     * 设置微信公众号的appid
     */
    private String appId;

    /**
     * 设置微信公众号的app secret
     */
    private String secret;

    /**
     * 设置微信公众号的token
     */
    private String token;

    /**
     * 设置微信公众号的EncodingAESKey
     */
    private String aesKey;

    /**
     * js域名
     */
    private String jsDomain;

    @Override
    public String toString() {
        return JsonTool.serialize(this);
    }
}
