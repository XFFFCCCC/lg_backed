package com.pcl.healthism.bussiness.survey.lg.listener;

import com.pcl.healthism.bussiness.common.tools.JsonTool;
import com.pcl.healthism.bussiness.survey.base.SurveySubmitEvent;
import com.pcl.healthism.bussiness.survey.lg.surveyscore.MentalScoreService;
import com.pcl.healthism.dao.mapper.LgMentalRecordHistoryMapper;
import com.pcl.healthism.dao.mapper.LgMentalRecordMapper;
import com.pcl.healthism.dao.po.LgMentalRecordHistoryPO;
import com.pcl.healthism.dao.po.LgMentalRecordPO;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LgMentalSurveyListener implements ApplicationListener<SurveySubmitEvent> {
    private final MentalScoreService mentalScoreService;
    private final LgMentalRecordMapper mentalRecordMapper;
    private final LgMentalRecordHistoryMapper mentalRecordHistoryMapper;

    @Override
    public void onApplicationEvent(SurveySubmitEvent event) {
        if (event.getSurveyId() != 105) {
            return;
        }
        String idCard = event.getUserId();
        long timestamp = event.getTimestamp();

        MentalScoreService.MentalResult result = mentalScoreService.calculate(event.getAnswers());
        //
        LgMentalRecordPO recordPO = mentalRecordMapper.query(idCard, 105);
        boolean isInsert = false;
        if (recordPO == null) {
            recordPO = new LgMentalRecordPO();
            isInsert = true;
            recordPO.setIdCard(idCard);
            recordPO.setAddTimestampMils(timestamp);
            recordPO.setSurveyId(105);
        }
        recordPO.setLogTimestampMils(timestamp);
        recordPO.setModTimestampMils(System.currentTimeMillis());
        recordPO.setScoreJson(JsonTool.serialize(result));
        if (isInsert) {
            mentalRecordMapper.insert(recordPO);
        } else {
            mentalRecordMapper.update(recordPO);
        }

        LgMentalRecordHistoryPO historyPO = new LgMentalRecordHistoryPO();
        historyPO.setIdCard(idCard);
        historyPO.setLogTimestampMils(timestamp);
        historyPO.setSurveyId(105);
        historyPO.setAnswerJson(JsonTool.serialize(event.getAnswers()));
        historyPO.setScoreJson(recordPO.getScoreJson());
        mentalRecordHistoryMapper.insert(historyPO);

    }
}
