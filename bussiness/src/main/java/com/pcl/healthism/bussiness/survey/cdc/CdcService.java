package com.pcl.healthism.bussiness.survey.temp;

import com.pcl.healthism.bussiness.common.tools.JsonTool;
import com.pcl.healthism.bussiness.common.tools.StringTool;
import com.pcl.healthism.dao.mapper.CdcAnswerMapper;
import com.pcl.healthism.dao.po.CdcAnswerPO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CdcService {

    private final CdcAnswerMapper cdcAnswerMapper;
    private Map<String, Set<Integer>> answerHashCode = new HashMap<>();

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

}
