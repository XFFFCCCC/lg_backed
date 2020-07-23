package com.pcl.healthism.web.controller;

import com.pcl.healthism.bussiness.common.tools.DateTool;
import com.pcl.healthism.bussiness.common.tools.IPTool;
import com.pcl.healthism.dao.mapper.EmotionLogMapper;
import com.pcl.healthism.dao.mapper.FoodEatenLogMapper;
import com.pcl.healthism.dao.po.EmotionRecordLogPO;
import com.pcl.healthism.dao.po.FoodEatenLogPO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Scanner;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/hospital/data")
public class DataController {

    private final EmotionLogMapper emotionLogMapper;
    private final FoodEatenLogMapper foodEatenLogMapper;

    @GetMapping("/query/emotion")
    public Object queryEmotion(HttpServletRequest request) {
        if (!IPTool.isInnerNetwork(request)) {
            return "not accessible";
        }
        long startTime = DateTool.startMilsOfDay(0);
        long endTime =startTime + 86400 *1000L;
        List<EmotionRecordLogPO> logs =  emotionLogMapper.queryWithTime(startTime , endTime);
        return logs;
    }

    @GetMapping("/query/food")
    public Object queryFood(HttpServletRequest request) {
        if (!IPTool.isInnerNetwork(request)) {
            return "not accessible";
        }
        long startTime = DateTool.startMilsOfDay(0);
        long endTime =startTime + 86400 *1000L;
        List<FoodEatenLogPO> foodEatenLogPOS = foodEatenLogMapper.queryWithGps(null, startTime, endTime, null, null, null);
        return foodEatenLogPOS;
    }

}
