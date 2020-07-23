package com.pcl.healthism.bussiness.survey.base.impl;

import com.pcl.healthism.bussiness.survey.base.SurveyService;
import com.pcl.healthism.bussiness.survey.base.SurveySubmitEvent;
import com.pcl.healthism.bussiness.survey.base.dto.AnswerRequest;
import com.pcl.healthism.bussiness.survey.base.entity.Answer;
import com.pcl.healthism.dao.mapper.SurveyInfoMapper;
import com.pcl.healthism.dao.po.AnswerPO;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SurveyServiceImpl implements SurveyService {
    private final SurveyInfoMapper surveyInfoMapper;
    private final ApplicationEventPublisher eventPublisher;

    private int Score(int id){
        int score = 0;
        switch (id){
            case 1:  score = 5; break;
            case 2:  score = 4; break;
            case 3:  score = 3; break;
            case 4:  score = 2; break;
            case 5:  score = 1; break;
            default:break;
        }
        return score;
    }

    @Override
    public int addSurveyAnswer(AnswerRequest answerRequest) {
        int score = 0;
        AnswerPO answerPO = new AnswerPO();
        String userId = answerRequest.getUserId();
        List<Answer> answers = answerRequest.getAnswers();
        for (Answer answer : answers) {
            answerPO.setUserId(userId);
            answerPO.setSurveyId(answerRequest.getSurveyId());
            answerPO.setQuestionId(answer.getQuestionId());
            answerPO.setAnswerId(answer.getOptionId());
            answerPO.setInvestTimeStamp(System.currentTimeMillis());
            surveyInfoMapper.addAnswer(answerPO);
            score += Score(answer.getOptionId());
        }
        eventPublisher.publishEvent(new SurveySubmitEvent(this,
                answerRequest.getUserId(),
                answerRequest.getSurveyId(),
                answerRequest.getAnswers()));
        return score;
    }

}
