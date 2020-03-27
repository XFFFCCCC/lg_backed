package com.pcl.healthism.bussiness.survey.lg.listener;

import com.pcl.healthism.bussiness.common.tools.JsonTool;
import com.pcl.healthism.bussiness.survey.base.SurveySubmitEvent;
import com.pcl.healthism.bussiness.survey.base.entity.Answer;
import com.pcl.healthism.bussiness.survey.lg.surveyscore.ScoreService;
import com.pcl.healthism.dao.mapper.LgSurveyRecordHistoryMapper;
import com.pcl.healthism.dao.mapper.LgSurveyRecordMapper;
import com.pcl.healthism.dao.po.LgSurveyRecordHistoryPO;
import com.pcl.healthism.dao.po.LgSurveyRecordPO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class LgSurveySubmitListener implements ApplicationListener<SurveySubmitEvent> {
    private final ScoreService scoreService;
    private final LgSurveyRecordMapper recordMapper;
    private final LgSurveyRecordHistoryMapper historyMapper;

    @Override
    public void onApplicationEvent(SurveySubmitEvent surveySubmitEvent) {
        if (surveySubmitEvent.getSurveyId() != 1 || surveySubmitEvent.getSurveyId() != 2) {
            return;
        }
        LgSurveyRecordPO recordPO = recordMapper.query(surveySubmitEvent.getUserId(), surveySubmitEvent.getSurveyId());
        if (recordPO == null) {
            log.error("not found record, event={}", surveySubmitEvent);
            return;
        }
        try {
            ScoreService.PhysiqueResult result = scoreService.calculate(surveySubmitEvent.getAnswers());
            recordPO.setPhysique(result.getResult());
            recordPO.setScoreJson(JsonTool.serialize(result.getScore()));
            recordPO.setLogTimestampMils(System.currentTimeMillis());
            recordPO.setModTimestampMils(System.currentTimeMillis());
            recordMapper.update(recordPO);
            //保存历史记录
            saveHistory(recordPO, surveySubmitEvent.getAnswers());
        } catch (Exception e) {
            log.error("process lg survey score error, event={}", surveySubmitEvent, e);
        }
    }

    private void saveHistory(LgSurveyRecordPO recordPO, List<Answer> answers) {
        LgSurveyRecordHistoryPO historyPO = new LgSurveyRecordHistoryPO();
        historyPO.setIdCard(recordPO.getIdCard());
        historyPO.setMobile(recordPO.getMobile());
        historyPO.setName(recordPO.getName());
        historyPO.setOpenId(recordPO.getOpenId());
        historyPO.setPhysique(recordPO.getPhysique());
        historyPO.setScoreJson(recordPO.getScoreJson());
        historyPO.setSurveyId(recordPO.getSurveyId());
        historyPO.setLogTimestampMils(recordPO.getLogTimestampMils());
        historyPO.setAnswerJson(JsonTool.serialize(answers));
        historyMapper.insert(historyPO);
    }
}
