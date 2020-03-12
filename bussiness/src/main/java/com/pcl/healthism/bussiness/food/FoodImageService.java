package com.pcl.healthism.bussiness.food;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.pcl.healthism.dao.mapper.FoodEatenLogMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
@RequiredArgsConstructor
public class FoodImageService {
    private Cache<String, Long> userFoodRecord;
    private final FoodEatenLogMapper foodEatenLogMapper;

    @PostConstruct
    private void init() {
        userFoodRecord = CacheBuilder.newBuilder()
                .maximumSize(10000)
                .expireAfterWrite(15, TimeUnit.MINUTES)
                .build();
    }

    public void saveImageUrl(String key, String url) {
        Long recordId = userFoodRecord.getIfPresent(key);
        if (recordId == null) {
            return;
        }
        foodEatenLogMapper.updateDesc(recordId, url);
    }

    public void put(String key, long recordId) {
        userFoodRecord.put(key, recordId);
    }

}
