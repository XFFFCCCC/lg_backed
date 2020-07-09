package com.pcl.healthism.web.service;

import com.pcl.healthism.bussiness.survey.base.entity.Answer;
import com.pcl.healthism.bussiness.survey.lg.surveyscore.MentalScoreService;
import com.pcl.healthism.web.BaseTest;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MentalScoreServiceTest extends BaseTest {
     @Autowired
     private MentalScoreService scoreService;

     @Test
     public void testService() {
         List<Answer> answers = new ArrayList<>();
         Random random = new Random();
         for(int i=1; i <=40; i++) {
             Answer one = new Answer();
             one.setQuestionId(i);
             one.setOptionId(random.nextInt(4)+1);
             answers.add(one);
         }
         logger.info("{}", scoreService.calculate(answers));
     }
}
