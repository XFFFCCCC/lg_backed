package com.pcl.healthism.bussiness.food;

import com.google.common.base.Strings;
import com.pcl.healthism.bussiness.common.service.recognition.FoodImageRecognition;
import com.pcl.healthism.bussiness.common.service.recognition.VoiceRecognition;
import com.pcl.healthism.bussiness.common.tools.FutureTool;
import com.pcl.healthism.bussiness.wxmp.common.service.session.WxSession;
import com.pcl.healthism.dao.mapper.FoodEatenLogMapper;
import com.pcl.healthism.dao.po.FoodEatenLogPO;
import com.pcl.healthism.dao.po.FoodInfoPO;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

@Service
@RequiredArgsConstructor
public class FoodService {

    private Logger logger = LoggerFactory.getLogger(FoodService.class);

    private final VoiceRecognition voiceRecognition;

    private final FoodImageRecognition foodImageRecognition;

    private final FoodMediaManager foodMediaManager;

    private final TextInterpreter textInterpreter;

    private final FoodEatenLogMapper foodEatenLogMapper;

    private final FoodInfo foodInfo;

    private final FoodImageService foodImageService;

    public void processVoice(FoodMessage message) {
        String filePath = foodMediaManager.saveAndGet(message.getMediaUrl(), message.getMessageType());
        String realText = message.getContent();
        if (Strings.isNullOrEmpty(realText)) {
            Future<String> futureText = voiceRecognition.asyncRecongnition(filePath);
            realText = FutureTool.get(futureText, "");
        }
        message.setMediaUrl(filePath);
        innerTextProcess(message, realText);
    }

    public void processText(FoodMessage message) {
        innerTextProcess(message, message.getContent());
    }

    private void innerTextProcess(FoodMessage message, String text) {
        if (text.isEmpty()) { //语音识别失败的，直接存储消息
            logger.warn("voice rec failed, message={}", message);
            return;
        }
        TextInterpreter.Result result = textInterpreter.solve(text);
        List<FoodEatenLogPO> logPOS;
        if (result.getIntent().equals(TextInterpreter.Intent.QUERY)) {
            TextInterpreter.Query query = result.getData();
            logPOS = doQuery(message, query);
        } else {
            //存储所有非查询类的消息
            if (result.getIntent() != TextInterpreter.Intent.RECORD) { //识别不了意图，什么都不返回
                return;
            }
            TextInterpreter.Record record = result.getData();
            if (record.isEmpty()) { //没有匹配到食物，直接返回
                return;
            }
            logPOS = doRecord(message, record.getFoodWeight(), record.getStar());
        }
//        if (!logPOS.isEmpty()) {
//            List<AppFoodsRecord> records = logPOS.stream()
//                    .map(l -> FoodTransformer.from(l, foodInfo.get(l.getFoodName())))
//                    .collect(Collectors.toList());
//            response.data(new FoodResponse("", records)).send();
//        }
    }

    private int periodToDays(Period period) {
        return period.getYears() * 365 + period.getMonths() * 30 + period.getDays();
    }

    private List<FoodEatenLogPO> doQuery(FoodMessage message, TextInterpreter.Query query) {
        Long begin = null;
        Long end = null;
        Integer meters = null;
        if (query.getPeriod() != Period.ZERO) {
            end = LocalDate.now().plusDays(1).atStartOfDay().atZone(ZoneId.systemDefault()).toEpochSecond() * 1000L;
            begin = end - periodToDays(query.getPeriod()) * 24 * 3600000L;
        }
        if (query.getMeters() != -1) {
            meters = query.getMeters();
        }
        return foodEatenLogMapper.queryWithGps(message.getUser().getUserId(),
                begin,
                end,
                message.getLatitude(),
                message.getLongitude(),
                meters);
    }

    private List<FoodEatenLogPO> doRecord(FoodMessage foodMessage,
                                          Map<String, Integer> foodMap,
                                          int star) {
        List<FoodEatenLogPO> logPOS = new ArrayList<>();
        foodMap.forEach((name, weight) -> {
            FoodInfoPO infoPO = foodInfo.get(name);
            if (infoPO != null) {
                FoodEatenLogPO log = new FoodEatenLogPO();
                //log.setMessageId(userMessagePO.getId());
                log.setFoodName(name);
                log.setWeight(weight);
                log.setFoodUrl(foodMessage.getMediaUrl());
                log.setLatitude(foodMessage.getLatitude());
                log.setLongitude(foodMessage.getLongitude());
                log.setLogContent(foodMessage.getContent());
                log.setLogTimestamp(System.currentTimeMillis());
                log.setLogType(foodMessage.getMessageType().getCode());
                log.setPreferenceStar(star);
                log.setUserId(foodMessage.getUserId());
                log.setUserMobile(foodMessage.getUserMobile());
                log.setDescFoodUrl("");
                foodEatenLogMapper.insert(log);
                logPOS.add(log);

                //todo 更新该消息为已回复
            }
        });
        return logPOS;
    }

    public void processImage(FoodMessage message) {
        String url = foodMediaManager.saveAndGet(message.getMediaUrl(), message.getMessageType());

        FoodEatenLogPO logPO = foodEatenLogMapper.queryLatest(message.getUserId());
        if ( logPO != null && (System.currentTimeMillis() - logPO.getLogTimestamp()) < 10*60*1000L) { //小于十分钟
            foodEatenLogMapper.updateDesc(logPO.getLogId(), url);
        }
    }

    public void processImage(String imageUrl, WxSession session) {
        String url = foodMediaManager.saveAndGet(imageUrl, FoodMessage.MessageType.IMAGE);
        foodImageService.saveImageUrl(session.getUser().getOpenId(), url);
    }
}
