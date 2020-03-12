package com.pcl.healthism.bussiness.wxmp.common.service;

import com.google.common.base.Strings;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.result.WxMpOAuth2AccessToken;
import org.springframework.stereotype.Service;

import javax.annotation.Nonnull;
import javax.annotation.PostConstruct;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class AccessTokenService {
    private static ListeningExecutorService executorService = MoreExecutors
            .listeningDecorator(Executors.newFixedThreadPool(1));
    private WxMpService wxMpService;
    public final static WxMpOAuth2AccessToken EMPTY = new WxMpOAuth2AccessToken();

    public AccessTokenService(WxMpService wxMpService) {
        this.wxMpService = wxMpService;
    }

    private LoadingCache<String, WxMpOAuth2AccessToken> tokens;


    @PostConstruct
    private void init() {
        tokens = CacheBuilder.newBuilder()
                .maximumSize(10000)
                .expireAfterWrite(5, TimeUnit.MINUTES)
                .build(new CacheLoader<String, WxMpOAuth2AccessToken>() {
                    public WxMpOAuth2AccessToken load(@Nonnull String key) {
                        return innerGetToken(key);
                    }

                    @Override
                    public ListenableFuture<WxMpOAuth2AccessToken> reload(String key, WxMpOAuth2AccessToken oldValue) throws Exception {
                        return executorService.submit(() -> innerGetToken(key));
                    }
                });
    }

    public WxMpOAuth2AccessToken getToken(String code) {
        if (Strings.isNullOrEmpty(code)) {
            return EMPTY;
        }
        try {
            return tokens.get(code);
        } catch (ExecutionException e) {
            log.error("get access token error, code={}", code, e);
            return EMPTY;
        }
    }

    private WxMpOAuth2AccessToken innerGetToken(String code) {
        try {
            return wxMpService.oauth2getAccessToken(code);
        } catch (WxErrorException e) {
            log.error("get accesstoken error,{}", e.getError());
            return EMPTY;
        }
    }
}
