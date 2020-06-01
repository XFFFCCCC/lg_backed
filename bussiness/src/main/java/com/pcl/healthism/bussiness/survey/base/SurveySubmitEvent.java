package com.pcl.healthism.bussiness.survey.base;

import com.pcl.healthism.bussiness.survey.base.entity.Answer;
import lombok.Data;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.context.ApplicationEvent;

import java.util.List;

@Data
public class SurveySubmitEvent extends ApplicationEvent {
    private String userId;
    private int surveyId;
    private List<Answer> answers;

    public SurveySubmitEvent(Object source, String userId, int surveyId, List<Answer> answers) {
        super(source);
        this.userId = userId;
        this.surveyId = surveyId;
        this.answers = answers;
    }
}
