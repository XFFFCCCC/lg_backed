package com.pcl.healthism.bussiness.survey.lg.gateway.impl;

import com.pcl.healthism.bussiness.survey.lg.dto.LgQueryRequest;
import com.pcl.healthism.bussiness.survey.lg.gateway.LgUserInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@Slf4j
public class LgUserInfoImpl implements LgUserInfo {
    private WebClient webClient;

    public LgUserInfoImpl(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("http://weixin.szlgzyy.com/")
                .build();
    }
    @Override
    public String submit(LgQueryRequest request) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>(2);
        formData.add("hospital_id", "1");
        formData.add("accessToken", request.getAccessToken());

        Mono<String> resp = webClient.post()
                .uri("/mps/auth/queryUserInfo")
                .body(BodyInserters.fromFormData(formData))
                .retrieve()
                .bodyToMono(String.class);
        return resp.block();
    }
}
