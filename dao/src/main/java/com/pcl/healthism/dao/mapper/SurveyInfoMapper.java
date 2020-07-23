package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.*;
import org.apache.ibatis.annotations.Param;

import java.util.ArrayList;
import java.util.List;

public interface SurveyInfoMapper {

    int addAnswer(AnswerPO answerInfoPO);

    List<AnswerPO> queryAnswer(@Param("surveyId") int surveyId);

    ArrayList<QuestionPO> queryQuestions(@Param("id") int id);

    ArrayList<OptionPO> queryOptions(@Param("surveyId") int surveyId,
                                     @Param("questionId") int questionId);

    SurveyPO querySurvey(@Param("id") int id);

    OptionPO queryOption(OptionPO optionPO);

    QuestionPO queryQuestion(QuestionPO questionPO);

    int insertSurvey(SurveyPO surveyPO);

    int insertQuestion(QuestionPO questionInfoPO);

    int insertOption(OptionPO optionInfoPO);

    int delQuestions(@Param("surveyId") int surveyId);

    int delQuestion(QuestionPO questionPO);

    int delSurvey(@Param("surveyId") int surveyId);

    int delOptions(@Param("surveyId") int surveyId);

    int delOption(OptionPO optionPO);

    int delAnswers(@Param("userId") String userId, @Param("surveyId") int surveyId);
}
