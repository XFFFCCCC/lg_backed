package com.pcl.healthism.web.service;

import com.pcl.healthism.bussiness.common.service.ModuleType;
import com.pcl.healthism.bussiness.common.service.rest.RestRequest;
import com.pcl.healthism.bussiness.common.tools.JsonTool;
import com.pcl.healthism.bussiness.manager.dto.DelEatenLogRequest;
import com.pcl.healthism.bussiness.manager.dto.EatenLogRequest;
import com.pcl.healthism.bussiness.userhealth.healthdata.HealthDataAuth;
import com.pcl.healthism.bussiness.userhealth.healthdata.dto.HealthDataRequest;
import com.pcl.healthism.bussiness.userhealth.healthdata.dto.HeartRate;
import com.pcl.healthism.bussiness.userhealth.healthdata.dto.Height;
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

import java.util.*;

public class UserHealthServiceTest extends BaseTest {
    @Autowired
    private WebApplicationContext applicationContext;

    @Autowired
    private HealthDataAuth healthDataAuth;

    private MockMvc mockMvc;

    @Before
    public void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(applicationContext).build();
    }

    @Test
    public void testHealthMessageQuery() throws Exception {
        RestRequest data = new RestRequest();
        data.setModule(ModuleType.USERHEALTH.getCode());
        data.setUserId("123");
        data.setFunc(1);
        data.setData("");
        String requestJson = JsonTool.serialize(data);
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/robot/sendmessage")
                .content(requestJson)
                .contentType(MediaType.APPLICATION_JSON_UTF8_VALUE)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.log())
                .andReturn();
        System.out.println(result.getResponse().getContentAsString());
        Assert.assertEquals(200, result.getResponse().getStatus());
    }

    @Test
    public void testUserEatenLogQuery() throws Exception {
        EatenLogRequest data = new EatenLogRequest();
        data.setUserId("1");
        data.setPage(1);
        data.setPageNum(1);
        String requestJson = JsonTool.serialize(data);
        System.out.println("wy"+requestJson);
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/hospital/chat/user/eatenLog")
                .content(requestJson)
                .header("Mmp", "manager")
                .contentType(MediaType.APPLICATION_JSON_UTF8_VALUE)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.log())
                .andReturn();
        System.out.println("wy"+requestJson);
        System.out.println(result.getResponse().getContentAsString());
        Assert.assertEquals(200, result.getResponse().getStatus());
    }

    @Test
    public void testStepUpload() throws Exception {
        Map<String, Integer> stepData =new HashMap<>();
        int step=5;
        stepData.put("step",step);
        RestRequest data = new RestRequest();
        data.setUserId("1");
        data.setData(stepData);
        data.setFunc(2);
        data.setModule(6);
        String requestJson = JsonTool.serialize(data);
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/hospital/sendmessage")
                .content(requestJson)
                .contentType(MediaType.APPLICATION_JSON_UTF8_VALUE)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.log())
                .andReturn();
        System.out.println(result.getResponse().getContentAsString());
        Assert.assertEquals(200, result.getResponse().getStatus());
    }

    @Test
    public void testEatenLogDel() throws Exception{
        DelEatenLogRequest data = new DelEatenLogRequest();
        data.setLogId(1);
        String requestJson = JsonTool.serialize(data);
        MvcResult result=mockMvc.perform(MockMvcRequestBuilders.post("/hospital/chat/user/deleatenlog")
                .content(requestJson)
                .header("Mmp", "manager")
                .contentType(MediaType.APPLICATION_JSON_UTF8_VALUE)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.log())
                .andReturn();
        System.out.println(result.getResponse().getContentAsString());
        Assert.assertEquals(200, result.getResponse().getStatus());
    }


    @Test
    public void testHealthMessageUpdate() throws Exception {
        RestRequest data = new RestRequest();
        data.setModule(ModuleType.USERHEALTH.getCode());
        data.setUserId("123");
        data.setFunc(2);
        Map<String,Object> innerData = new HashMap<>();
        innerData.put("birthday", "2019-03");
        innerData.put("height", "180");
        innerData.put("weight", "76.5");
        innerData.put("sex", "男");
        innerData.put("physique","体胖痰湿体质");
        innerData.put("bloodGlucose", "6.5");
        //innerData.put("interventionPrograms", Lists.newArrayList("药膳包", "足浴包"));
        data.setData(innerData);
        String requestJson = JsonTool.serialize(data);
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/robot/sendmessage")
                .content(requestJson)
                .contentType(MediaType.APPLICATION_JSON_UTF8_VALUE)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.log())
                .andReturn();
        Assert.assertEquals(200, result.getResponse().getStatus());
    }

    @Test
    public void testHealthDataInsert() throws Exception {
        HealthDataRequest data = new HealthDataRequest();
        com.pcl.healthism.bussiness.userhealth.healthdata.dto.Member member = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.Member();
        //member.setAge("888");
        //member.setMobile("15864009878");
        data.setMember(member);
        Height height = new Height();
        height.setHeight("12");
        data.setHeight(height);
        data.setId("154");
        data.setMachineId("888");
        data.setMeasureTime("2019-04-09 20:32:04");


        com.pcl.healthism.bussiness.userhealth.healthdata.dto.Fat fat = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.Fat();
        data.setFat(fat);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.MinFat minFat = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.MinFat();
        data.setMinFat(minFat);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.BloodPressure bloodPressure = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.BloodPressure();
        data.setBloodPressure(bloodPressure);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.BloodOxygen bloodOxygen = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.BloodOxygen();
        data.setBloodOxygen(bloodOxygen);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.Ecg ecg = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.Ecg();
        data.setEcg(ecg);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.PEEcg peEcg = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.PEEcg();
        data.setPeEcg(peEcg);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.Temperature temperature = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.Temperature();
        data.setTemperature(temperature);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.Whr whr = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.Whr();
        data.setWhr(whr);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.BloodSugar bloodSugar = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.BloodSugar();
        data.setBloodSugar(bloodSugar);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.Ua ua = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.Ua();
        data.setUa(ua);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.Chol chol = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.Chol();
        data.setChol(chol);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.BloodFat bloodFat = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.BloodFat();
        data.setBloodFat(bloodFat);
        com.pcl.healthism.bussiness.userhealth.healthdata.dto.Cardiovascular cardiovascular = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.Cardiovascular();
        data.setCardiovascular(cardiovascular);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.BMD bmd = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.BMD();
        data.setBmd(bmd);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.Alcohol alcohol = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.Alcohol();
        data.setAlcohol(alcohol);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.Lung lung = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.Lung();
        data.setLung(lung);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.Hb hb = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.Hb();
        data.setHb(hb);

        com.pcl.healthism.bussiness.userhealth.healthdata.dto.Urinalysis urinalysis = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.Urinalysis();
        data.setUrinalysis(urinalysis);

        List<HeartRate> heartRate = new ArrayList<>();
        data.setHeartRate(heartRate);


        String requestJson = JsonTool.serialize(data);
        String aCode = new Random().nextDouble() + "";
        String auth = healthDataAuth.getAuth(aCode,requestJson);
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/hospital/healthData")
                .content(requestJson)
                .header("Acode",aCode)
                .header("Auth",auth)
                .contentType(MediaType.APPLICATION_JSON_UTF8_VALUE)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.log())
                .andReturn();
        System.out.println(result.getResponse().getContentAsString());
        Assert.assertEquals(200, result.getResponse().getStatus());
    }


    @Test
    public void testFindHealthData() throws Exception {
        HealthDataRequest data = new HealthDataRequest();
        com.pcl.healthism.bussiness.userhealth.healthdata.dto.Member member = new com.pcl.healthism.bussiness.userhealth.healthdata.dto.Member();
        member.setMobile("15864009878");
        data.setMember(member);
        String requestJson = JsonTool.serialize(data);
        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/hospital/findHealthData")
                .content(requestJson)
                .contentType(MediaType.APPLICATION_JSON_UTF8_VALUE)
                .accept(MediaType.APPLICATION_JSON))
                .andDo(MockMvcResultHandlers.log())
                .andReturn();
        System.out.println(result.getResponse().getContentAsString());
        Assert.assertEquals(200, result.getResponse().getStatus());
    }
}
