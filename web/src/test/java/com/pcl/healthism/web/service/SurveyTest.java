package com.pcl.healthism.web.service;

import com.pcl.healthism.bussiness.common.tools.JsonTool;
import com.pcl.healthism.bussiness.survey.base.dto.AnswerRequest;
import com.pcl.healthism.bussiness.survey.base.dto.AddRequest;
import com.pcl.healthism.bussiness.survey.base.dto.QueryRequest;
import com.pcl.healthism.bussiness.survey.base.entity.Answer;
import com.pcl.healthism.bussiness.survey.base.entity.Option;
import com.pcl.healthism.bussiness.survey.base.entity.Question;
import com.pcl.healthism.bussiness.survey.lg.dto.LgQueryRequest;
import com.pcl.healthism.web.BaseTest;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.ArrayList;
import java.util.List;

public class SurveyTest extends BaseTest {
    @Autowired
    private WebApplicationContext applicationContext;

    private MockMvc mockMvc;

    @Before
    public void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(applicationContext).build();
    }

    @Test
    public void testSurveyInsert() throws Exception {
        AnswerRequest data = new AnswerRequest();
        List<Answer> answers = new ArrayList<>();
        Answer answer = new Answer();
        data.setSurveyId(1);
        answer.setQuestionId(1);
        answer.setOptionId(1);
        answers.add(answer);
        data.setUserId("18126367490");
        data.setAnswers(answers);
        String requestJson = JsonTool.serialize(data);
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/hospital/survey/uploadAnswer")
                .content(requestJson)
                .contentType(MediaType.APPLICATION_JSON_UTF8_VALUE)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.log())
                .andReturn();
        System.out.println(result.getResponse().getContentAsString());
        Assert.assertEquals(200, result.getResponse().getStatus());
    }

    @Test
    public void testSurveyQuery() throws Exception {
        QueryRequest data = new QueryRequest();
        data.setSurveyId(2);
        String requestJson = JsonTool.serialize(data);
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/hospital/survey/querySurvey")
                .content(requestJson)
                .contentType(MediaType.APPLICATION_JSON_UTF8_VALUE)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.log())
                .andReturn();
        System.out.println(result.getResponse().getContentAsString());
        Assert.assertEquals(200, result.getResponse().getStatus());
    }

    @Test
    public void testQueryWithToken() throws Exception {
        LgQueryRequest data = new LgQueryRequest();
        data.setAccessToken("10300d9d84cfe465a8f7e7b5a51959d9");
        String requestJson = JsonTool.serialize(data);
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/hospital/survey/lg/queryWithToken")
                .content(requestJson)
                .contentType(MediaType.APPLICATION_JSON_UTF8_VALUE)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.log())
                .andReturn();
        System.out.println(result.getResponse().getContentAsString());
        Assert.assertEquals(200, result.getResponse().getStatus());
    }

    @Test
    public void testSurveyAdd() throws Exception {
        int flag =  1;
        AddRequest data = new AddRequest();
        List<Option> options = new ArrayList<>();
        List<Question> questions = new ArrayList<>();
        if(flag==0)
        {
            for(int i=1;i<=5;i++){
                Option option = new Option();
                switch (i){
                    case 1: option.setOptionId(i);option.setOptionDesc("没有(或不)");break;
                    case 2: option.setOptionId(i);option.setOptionDesc("很少");break;
                    case 3: option.setOptionId(i);option.setOptionDesc("有时");break;
                    case 4: option.setOptionId(i);option.setOptionDesc("经常");break;
                    case 5: option.setOptionId(i);option.setOptionDesc("总是");break;
                }
                options.add(option);
            }
            for(int i =1;i<=60;i++){
                Question question = new Question();
                question.setQuestionId(i);
                question.setQuestionType("1");
                question.setOptions(options);
                switch (i){
                    case 1: question.setQuestionDesc("您精力充沛吗?");break;
                    case 2: question.setQuestionDesc("您容易疲乏吗?");break;
                    case 3: question.setQuestionDesc("您容易气短(呼吸短促，接不上气)吗?");break;
                    case 4: question.setQuestionDesc("您容易心慌吗?");break;
                    case 5: question.setQuestionDesc("您容易头晕或站起时晕眩吗?");break;
                    case 6: question.setQuestionDesc("您喜欢安静、懒得说话吗?");break;
                    case 7: question.setQuestionDesc("您说话声音低弱无力吗?");break;
                    case 8: question.setQuestionDesc("您感到闷闷不乐、情绪低沉吗?");break;
                    case 9: question.setQuestionDesc("您容易精神紧张、焦虑不安吗?");break;
                    case 10: question.setQuestionDesc("您多愁善感、感情脆弱吗?");break;
                    case 11: question.setQuestionDesc("您容易感到害怕或受到惊吓吗?");break;
                    case 12: question.setQuestionDesc("您肋胁部或乳房胀痛吗?");break;
                    case 13: question.setQuestionDesc("您感到胸闷或腹部胀满吗?");break;
                    case 14: question.setQuestionDesc("您无缘无故叹气吗?");break;
                    case 15: question.setQuestionDesc("您感到身体沉重不轻松或不爽快吗?");break;
                    case 16: question.setQuestionDesc("您感到手脚心发热吗?");break;
                    case 17: question.setQuestionDesc("您手脚发凉吗?");break;
                    case 18: question.setQuestionDesc("您胃脘部、背部或腰膝部怕怜吗?");break;
                    case 19: question.setQuestionDesc("您感到怕冷、衣服比别人穿得多吗?");break;
                    case 20: question.setQuestionDesc("您感觉身体、脸上发热吗?");break;
                    case 21: question.setQuestionDesc("您比一般人耐受不了寒冷(冬天的寒冷或冷空调、电扇等)吗?");break;
                    case 22: question.setQuestionDesc("您比别人容易患感冒吗?");break;
                    case 23: question.setQuestionDesc("您没有感冒时也会打喷嚏吗?");break;
                    case 24: question.setQuestionDesc("您没有感冒时也会鼻塞、流鼻涕吗?");break;
                    case 25: question.setQuestionDesc("您有因季节变化、温度变化或异味等原因而咳喘的现象吗?");break;
                    case 26: question.setQuestionDesc("您活动量稍大就容易出虚汗吗?");break;
                    case 27: question.setQuestionDesc("您容易忘事（健忘）吗?");break;
                    case 28: question.setQuestionDesc("您有额部油脂分泌多的现象吗?");break;
                    case 29: question.setQuestionDesc("您口唇的颜色比一般人红吗?");break;
                    case 30: question.setQuestionDesc("您容易过敏(对药物、食物、气味、花粉或在季节交替、气候变化时)吗?");break;
                    case 31: question.setQuestionDesc("您的皮肤容易起荨麻疹(风团、风疹块、风疙瘩)吗?");break;
                    case 32: question.setQuestionDesc("您的皮肤因过敏出现过紫癜(紫红色瘀点、瘀斑)吗?");break;
                    case 33: question.setQuestionDesc("您的皮肤常在不知不觉中出现青紫瘀斑(皮下出血)吗?");break;
                    case 34: question.setQuestionDesc("您的皮肤一抓就红，并出现抓痕吗?");break;
                    case 35: question.setQuestionDesc("您皮肤或口唇干吗?");break;
                    case 36: question.setQuestionDesc("您两颧部有细微红丝吗?");break;
                    case 37: question.setQuestionDesc("您身体上有哪里疼痛吗?");break;
                    case 38: question.setQuestionDesc("您面部两颧潮红或偏红吗?");break;
                    case 39: question.setQuestionDesc("您面部或鼻部有油腻感或者油亮发光吗?");break;
                    case 40: question.setQuestionDesc("您面色晦暗，或容易出现褐斑吗?");break;
                    case 41: question.setQuestionDesc("您易生痤疮或者疮疖吗?");break;
                    case 42: question.setQuestionDesc("您上眼睑比别人肿（上眼睑有轻微隆起的现象）吗?");break;
                    case 43: question.setQuestionDesc("您容易有黑眼圈吗?");break;
                    case 44: question.setQuestionDesc("您感到眼睛干涩吗?");break;
                    case 45: question.setQuestionDesc("您口唇颜色偏暗吗?");break;
                    case 46: question.setQuestionDesc("您感到口干咽燥，总想喝水吗?");break;
                    case 47: question.setQuestionDesc("您咽喉部有异物感且吐之不出、咽之不下吗?");break;
                    case 48: question.setQuestionDesc("您感到口苦或嘴里有异味吗?");break;
                    case 49: question.setQuestionDesc("您嘴里有粘粘的感觉吗?");break;
                    case 50: question.setQuestionDesc("您腹部肥满松软吗?");break;
                    case 51: question.setQuestionDesc("您平时痰多，特别是咽喉部总感到有痰堵着吗?");break;
                    case 52: question.setQuestionDesc("您吃(喝)凉的东西会感到不舒服或者怕吃(喝)凉的东西吗?");break;
                    case 53: question.setQuestionDesc("您能适应外界自然和社会环境的变化吗?");break;
                    case 54: question.setQuestionDesc("您容易失眠吗?");break;
                    case 55: question.setQuestionDesc("您受凉或吃(喝)凉的东西后，容易腹泻（拉肚子）吗?");break;
                    case 56: question.setQuestionDesc("您大便粘滞不爽、有解不尽的感觉吗?");break;
                    case 57: question.setQuestionDesc("您容易便秘或大便干燥吗?");break;
                    case 58: question.setQuestionDesc("您舌苔厚腻或有舌苔厚厚的感觉吗?");break;
                    case 59: question.setQuestionDesc("您小便时尿道有发热感、尿色浓(深)吗?");break;
                    case 60: question.setQuestionDesc("您的阴囊部位潮湿吗?");break;
                }
                questions.add(question);

            }

            data.setSurveyId(1);
            data.setSurveyTitle("中医体质辨识问卷(男)");
            data.setSurveyDesc("");
            data.setQuestion(questions);
        }else{
            for(int i=1;i<=5;i++){
                Option option = new Option();
                switch (i){
                    case 1: option.setOptionId(i);option.setOptionDesc("没有(或不)");break;
                    case 2: option.setOptionId(i);option.setOptionDesc("很少");break;
                    case 3: option.setOptionId(i);option.setOptionDesc("有时");break;
                    case 4: option.setOptionId(i);option.setOptionDesc("经常");break;
                    case 5: option.setOptionId(i);option.setOptionDesc("总是");break;
                }
                options.add(option);
            }
            for(int i =1;i<=60;i++){
                Question question = new Question();
                question.setQuestionId(i);
                question.setQuestionType("1");
                question.setOptions(options);
                switch (i){
                    case 1: question.setQuestionDesc("您精力充沛吗?");break;
                    case 2: question.setQuestionDesc("您容易疲乏吗?");break;
                    case 3: question.setQuestionDesc("您容易气短(呼吸短促，接不上气)吗?");break;
                    case 4: question.setQuestionDesc("您容易心慌吗?");break;
                    case 5: question.setQuestionDesc("您容易头晕或站起时晕眩吗?");break;
                    case 6: question.setQuestionDesc("您喜欢安静、懒得说话吗?");break;
                    case 7: question.setQuestionDesc("您说话声音低弱无力吗?");break;
                    case 8: question.setQuestionDesc("您感到闷闷不乐、情绪低沉吗?");break;
                    case 9: question.setQuestionDesc("您容易精神紧张、焦虑不安吗?");break;
                    case 10: question.setQuestionDesc("您多愁善感、感情脆弱吗?");break;
                    case 11: question.setQuestionDesc("您容易感到害怕或受到惊吓吗?");break;
                    case 12: question.setQuestionDesc("您肋胁部或乳房胀痛吗?");break;
                    case 13: question.setQuestionDesc("您感到胸闷或腹部胀满吗?");break;
                    case 14: question.setQuestionDesc("您无缘无故叹气吗?");break;
                    case 15: question.setQuestionDesc("您感到身体沉重不轻松或不爽快吗?");break;
                    case 16: question.setQuestionDesc("您感到手脚心发热吗?");break;
                    case 17: question.setQuestionDesc("您手脚发凉吗?");break;
                    case 18: question.setQuestionDesc("您胃脘部、背部或腰膝部怕怜吗?");break;
                    case 19: question.setQuestionDesc("您感到怕冷、衣服比别人穿得多吗?");break;
                    case 20: question.setQuestionDesc("您感觉身体、脸上发热吗?");break;
                    case 21: question.setQuestionDesc("您比一般人耐受不了寒冷(冬天的寒冷或冷空调、电扇等)吗?");break;
                    case 22: question.setQuestionDesc("您比别人容易患感冒吗?");break;
                    case 23: question.setQuestionDesc("您没有感冒时也会打喷嚏吗?");break;
                    case 24: question.setQuestionDesc("您没有感冒时也会鼻塞、流鼻涕吗?");break;
                    case 25: question.setQuestionDesc("您有因季节变化、温度变化或异味等原因而咳喘的现象吗?");break;
                    case 26: question.setQuestionDesc("您活动量稍大就容易出虚汗吗?");break;
                    case 27: question.setQuestionDesc("您容易忘事（健忘）吗?");break;
                    case 28: question.setQuestionDesc("您有额部油脂分泌多的现象吗?");break;
                    case 29: question.setQuestionDesc("您口唇的颜色比一般人红吗?");break;
                    case 30: question.setQuestionDesc("您容易过敏(对药物、食物、气味、花粉或在季节交替、气候变化时)吗?");break;
                    case 31: question.setQuestionDesc("您的皮肤容易起荨麻疹(风团、风疹块、风疙瘩)吗?");break;
                    case 32: question.setQuestionDesc("您的皮肤因过敏出现过紫癜(紫红色瘀点、瘀斑)吗?");break;
                    case 33: question.setQuestionDesc("您的皮肤常在不知不觉中出现青紫瘀斑(皮下出血)吗?");break;
                    case 34: question.setQuestionDesc("您的皮肤一抓就红，并出现抓痕吗?");break;
                    case 35: question.setQuestionDesc("您皮肤或口唇干吗?");break;
                    case 36: question.setQuestionDesc("您两颧部有细微红丝吗?");break;
                    case 37: question.setQuestionDesc("您身体上有哪里疼痛吗?");break;
                    case 38: question.setQuestionDesc("您面部两颧潮红或偏红吗?");break;
                    case 39: question.setQuestionDesc("您面部或鼻部有油腻感或者油亮发光吗?");break;
                    case 40: question.setQuestionDesc("您面色晦暗，或容易出现褐斑吗?");break;
                    case 41: question.setQuestionDesc("您易生痤疮或者疮疖吗?");break;
                    case 42: question.setQuestionDesc("您上眼睑比别人肿（上眼睑有轻微隆起的现象）吗?");break;
                    case 43: question.setQuestionDesc("您容易有黑眼圈吗?");break;
                    case 44: question.setQuestionDesc("您感到眼睛干涩吗?");break;
                    case 45: question.setQuestionDesc("您口唇颜色偏暗吗?");break;
                    case 46: question.setQuestionDesc("您感到口干咽燥，总想喝水吗?");break;
                    case 47: question.setQuestionDesc("您咽喉部有异物感且吐之不出、咽之不下吗?");break;
                    case 48: question.setQuestionDesc("您感到口苦或嘴里有异味吗?");break;
                    case 49: question.setQuestionDesc("您嘴里有粘粘的感觉吗?");break;
                    case 50: question.setQuestionDesc("您腹部肥满松软吗?");break;
                    case 51: question.setQuestionDesc("您平时痰多，特别是咽喉部总感到有痰堵着吗?");break;
                    case 52: question.setQuestionDesc("您吃(喝)凉的东西会感到不舒服或者怕吃(喝)凉的东西吗?");break;
                    case 53: question.setQuestionDesc("您能适应外界自然和社会环境的变化吗?");break;
                    case 54: question.setQuestionDesc("您容易失眠吗?");break;
                    case 55: question.setQuestionDesc("您受凉或吃(喝)凉的东西后，容易腹泻（拉肚子）吗?");break;
                    case 56: question.setQuestionDesc("您大便粘滞不爽、有解不尽的感觉吗?");break;
                    case 57: question.setQuestionDesc("您容易便秘或大便干燥吗?");break;
                    case 58: question.setQuestionDesc("您舌苔厚腻或有舌苔厚厚的感觉吗?");break;
                    case 59: question.setQuestionDesc("您小便时尿道有发热感、尿色浓(深)吗?");break;
                    case 60: question.setQuestionDesc("您带下色黄(白带颜色发黄)吗?");break;
                }
                questions.add(question);

            }

            data.setSurveyId(2);
            data.setSurveyTitle("中医体质辨识问卷(女)");
            data.setSurveyDesc("");
            data.setQuestion(questions);

        }

        String requestJson = JsonTool.serialize(data);
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/hospital/survey/addSurvey")
                .content(requestJson)
                .contentType(MediaType.APPLICATION_JSON_UTF8_VALUE)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.log())
                .andReturn();
        System.out.println(result.getResponse().getContentAsString());
        Assert.assertEquals(200, result.getResponse().getStatus());
    }

}

