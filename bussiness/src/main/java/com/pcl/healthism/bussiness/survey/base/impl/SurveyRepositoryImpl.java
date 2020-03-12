package com.pcl.healthism.bussiness.survey.base.impl;

import com.pcl.healthism.bussiness.survey.base.dto.AddRequest;
import com.pcl.healthism.bussiness.survey.base.dto.QueryRequest;
import com.pcl.healthism.bussiness.survey.base.entity.Option;
import com.pcl.healthism.bussiness.survey.base.entity.Question;
import com.pcl.healthism.bussiness.survey.base.entity.Survey;
import com.pcl.healthism.bussiness.survey.base.repository.SurveyRepository;
import com.pcl.healthism.dao.mapper.SurveyInfoMapper;
import com.pcl.healthism.dao.po.OptionPO;
import com.pcl.healthism.dao.po.QuestionPO;
import com.pcl.healthism.dao.po.SurveyPO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SurveyRepositoryImpl implements SurveyRepository {

    private final SurveyInfoMapper surveyInfoMapper;

    // 返回选项列表
    private ArrayList<Option> getOptionList(int surveyId,int questionId){
        ArrayList<Option> options = new ArrayList<>();
        ArrayList<OptionPO> optionPOS = surveyInfoMapper.queryOptions(surveyId,questionId);
        for (OptionPO optionPO : optionPOS) {
            Option option = new Option();
            option.setOptionId(optionPO.getOptionId());
            option.setOptionDesc(optionPO.getOptionDesc());
            options.add(option);
        }
        return options;
    }

    // 返回问题列表
    private ArrayList<Question> getQuestionList(int surveyId){
        ArrayList<Question> questions = new ArrayList<Question>();
        ArrayList<QuestionPO> questionPOS = surveyInfoMapper.queryQuestions(surveyId);
        for (QuestionPO questionPO : questionPOS) {
            int questionId = questionPO.getQuestionId();
            Question question = new Question();
            question.setQuestionId(questionId);
            question.setQuestionDesc(questionPO.getQuestionDesc());
            question.setQuestionType(questionPO.getQuestionType());
            question.setOptions(getOptionList(surveyId,questionId));
            questions.add(question);
        }
        return questions;
    }

    // 返回问卷信息
    private  SurveyPO getSurvey(int surveyId) {
        SurveyPO surveyInfoPO = surveyInfoMapper.querySurvey(surveyId);
        if(surveyInfoPO !=null ){
            return surveyInfoPO;
        }
        return null;
    }

    // 插入问卷信息
    private  boolean insertSurvey(SurveyPO surveyPO) {
        if (surveyInfoMapper.querySurvey(surveyPO.getSurveyId())!=null) {
            return false;
        } else {
            surveyInfoMapper.insertSurvey(surveyPO);
            return true;
        }
    }

    // 插入问题信息
    private  boolean insertQuestion(QuestionPO questionPO){
         if (surveyInfoMapper.queryQuestion(questionPO)!=null) {
            return false;
        } else {
            surveyInfoMapper.insertQuestion(questionPO);
            return true;
        }
    }

    // 插入选项信息
    private  boolean insertOption(OptionPO optionPO){
        if (surveyInfoMapper.queryOption(optionPO)!=null) {
            return false;
        } else {
            surveyInfoMapper.insertOption(optionPO);
            return true;
        }
    }

    // 删除问卷
    private void delSurvey(int surveyId){
        surveyInfoMapper.delSurvey(surveyId);
        surveyInfoMapper.delQuestions(surveyId);
        surveyInfoMapper.delOptions(surveyId);
    }

    @Override
    public String add(AddRequest request) {
        int surveyId = request.getSurveyId();
        SurveyPO surveyPO = new SurveyPO();
        surveyPO.setSurveyId(request.getSurveyId());
        surveyPO.setSurveyTitle(request.getSurveyTitle());
        surveyPO.setSurveyDesc(request.getSurveyDesc());
        if(!(insertSurvey(surveyPO))){
            return "Survey Already Exist";
        }
        else {
            List<Question> questions = request.getQuestion();
            for (Question question : questions) {
                int questionId =question.getQuestionId();
                String questionType = question.getQuestionType();
                String questionDesc = question.getQuestionDesc();
                QuestionPO questionPO = new QuestionPO();
                questionPO.setSurveyId(surveyId);
                questionPO.setQuestionId(questionId);
                questionPO.setQuestionType(questionType);
                questionPO.setQuestionDesc(questionDesc);
                if(!(insertQuestion(questionPO))){
                    delSurvey(surveyId);
                    return "Question Already Exist";
                }
                else {
                    List<Option> options = question.getOptions();
                    for (Option option : options) {
                        OptionPO optionPO = new OptionPO();
                        optionPO.setSurveyId(surveyId);
                        optionPO.setQuestionId(questionId);
                        optionPO.setOptionId(option.getOptionId());
                        optionPO.setOptionDesc(option.getOptionDesc());
                        if(!(insertOption(optionPO))){
                            delSurvey(surveyId);
                            return "Option Already Exist";
                        }
                    }
                }
            }
            return "success";
        }
    }

    @Override
    public Survey query(QueryRequest queryRequest) {
        int surveyId = queryRequest.getSurveyId();
        SurveyPO surveyPO = getSurvey(surveyId);
        if(surveyPO !=null ){
            Survey survey = new Survey();
            survey.setSurveyId(surveyId);
            survey.setSurveyTitle(surveyPO.getSurveyTitle());
            survey.setSurveyDesc(surveyPO.getSurveyDesc());
            survey.setQuestion(getQuestionList(surveyId));
            return survey;
        }
        return null;
    }

}
