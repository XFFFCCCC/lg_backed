package com.pcl.healthism.bussiness.survey.lg.listener;

import com.pcl.healthism.bussiness.survey.base.SurveySubmitEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
public class LgMentalSurveyListener implements ApplicationListener<SurveySubmitEvent> {

    @Override
    public void onApplicationEvent(SurveySubmitEvent event) {
        if (event.getSurveyId() != 105) {
            return;
        }


    }
}
