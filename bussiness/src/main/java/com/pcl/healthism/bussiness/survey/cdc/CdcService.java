package com.pcl.healthism.bussiness.survey.cdc;

import com.pcl.healthism.bussiness.common.tools.JsonTool;
import com.pcl.healthism.bussiness.common.tools.StringTool;
import com.pcl.healthism.dao.mapper.CdcAnswerMapper;
import com.pcl.healthism.dao.po.CdcAnswerPO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class CdcService {

    private final CdcAnswerMapper cdcAnswerMapper;
    private Map<String, Set<Integer>> answerHashCode = new HashMap<>();
    private final static List<CdcHabit.Question> HABIT_TYPE = new ArrayList<>();

    public long submitAnswer(CdcAnswer answer) {
        if (StringTool.isEmpty(answer.getIdCard())) {
            throw new IllegalArgumentException("用户不存在");
        }
        answerHashCode.putIfAbsent(answer.getIdCard(), new HashSet<>());
        String answerJson = JsonTool.serialize(answer.getAnswers());
        if (!answerHashCode.get(answer.getIdCard()).add(answerJson.hashCode())) {
            throw new IllegalStateException("重复提交");
        }
        CdcAnswerPO answerPO = new CdcAnswerPO();
        answerPO.setIdCard(answer.getIdCard());
        answerPO.setName(answer.getName());
        answerPO.setMobile(answer.getMobile());
        answerPO.setOpenId(answer.getOpenId());
        answerPO.setSurveyId(answer.getSurveyId());
        answerPO.setAnswer(answerJson);
        answerPO.setTimestamp(System.currentTimeMillis());
        cdcAnswerMapper.insert(answerPO);
        return answerPO.getId();

    }

    public CdcHabit queryHabit(String idCard) {
        return query(idCard, 1101);
    }

    private CdcHabit query(String idCard, int surveyId) {
        if (StringTool.isEmpty(idCard)) {
            throw new IllegalArgumentException("用户不存在");
        }
        CdcAnswerPO answerPO = cdcAnswerMapper.queryLatest(idCard, surveyId);
        if (answerPO == null) return CdcHabit.EMPTY;
        CdcHabit result = new CdcHabit();
        result.setTimestamp(answerPO.getTimestamp());
        result.setAnswers(JsonTool.parse(answerPO.getAnswer(), HABIT_TYPE.getClass()));
        return  result;
    }

    public CdcHabit querySleep(String idCard) {
        return query(idCard, 1102);
    }

}
