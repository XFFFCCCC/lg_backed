package com.pcl.healthism.web.controller;

import com.pcl.healthism.bussiness.common.service.recognition.FaceRecognition;
import com.pcl.healthism.bussiness.common.tools.DateTool;
import com.pcl.healthism.bussiness.common.tools.IPTool;
import com.pcl.healthism.bussiness.survey.lg.gateway.LgUserInfo;
import com.pcl.healthism.bussiness.survey.base.SurveyService;
import com.pcl.healthism.bussiness.survey.base.dto.AddRequest;
import com.pcl.healthism.bussiness.survey.base.dto.AnswerRequest;
import com.pcl.healthism.bussiness.survey.base.dto.QueryRequest;
import com.pcl.healthism.bussiness.survey.base.repository.SurveyRepository;
import com.pcl.healthism.bussiness.survey.lg.LgSurveyService;
import com.pcl.healthism.bussiness.survey.lg.dto.LgQueryRequest;
import com.pcl.healthism.bussiness.survey.lg.dto.LgSurveyRequest;
import com.pcl.healthism.bussiness.survey.lg.dto.OpenIdLoginRequest;
import com.pcl.healthism.dao.jdbc.LgSurveyJdbc;
import com.pcl.healthism.web.controller.dto.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@Slf4j
@CrossOrigin(origins = "*", allowCredentials = "true")
@RestController
@RequestMapping("/hospital/survey")
public class SurveyController {

    @Autowired
    private SurveyRepository surveyRepository;
    @Autowired
    private SurveyService surveyService;
    @Autowired
    private LgSurveyService lgSurveyService;
    @Autowired
    private LgUserInfo infoPost;

    @Autowired
    private FaceRecognition faceRecognition;

    @Autowired
    private LgSurveyJdbc lgSurveyJdbc;

    @PostMapping(value = "/uploadAnswer", produces = "application/json;charset=UTF-8")
    public Object uploadAnswer(@RequestBody AnswerRequest request) {
        log.info("receive message ,body = {}", request);
        return Response.success(surveyService.addSurveyAnswer(request));
    }

    @GetMapping(value = "/querySurvey", produces = "application/json;charset=UTF-8")
    public Object querySurvey(QueryRequest request) {
        return Response.success(surveyRepository.query(request));
    }

    @PostMapping(value = "/addSurvey", produces = "application/json;charset=UTF-8")
    public Object uploadSurvey(@RequestBody AddRequest request) {
        log.info("receive message ,body = {}", request);
        return Response.success(surveyRepository.add(request));
    }

    @PostMapping(value = "/lg/login", produces = "application/json;charset=UTF-8")
    public Object login(@RequestBody LgSurveyRequest request) {
        log.info("receive message ,body = {}", request);
        return Response.success(lgSurveyService.login(request));
    }

    @PostMapping(value = "/lg/loginWithOpenId", produces = "application/json;charset=UTF-8")
    public Object loginWithOpenId(@RequestBody OpenIdLoginRequest request) {
        log.info("receive message ,body = {}", request);
        return Response.success(lgSurveyService.loginWithOpenId(request));
    }

    @PostMapping(value = "/lg/resetSurvey", produces = "application/json;charset=UTF-8")
    public Object resetSurvey(@RequestBody LgSurveyRequest request) {
        return Response.success(lgSurveyService.resetSurvey(request));
    }

    @GetMapping(value = "/lg/query")
    public Object query(LgSurveyRequest request) {
        return Response.success(lgSurveyService.query(request));
    }

    @PostMapping(value = "/lg/queryWithToken", produces = "application/json;charset=UTF-8")
    public Response queryWithToken(@RequestBody LgQueryRequest request) {
        log.info("receive message ,body = {}", request);
        return Response.success(infoPost.submit(request));
    }

    @PostMapping(value = "/lg/recFace")
    public Response recFace(String imageBase64) {
        String prefix = "base64,";
        int id = imageBase64.indexOf(prefix);
        if (id > 0) {
            imageBase64 = imageBase64.substring(id + prefix.length());
        }
        String result = faceRecognition.recognition(imageBase64);
        return Response.success(result);
    }

    @GetMapping(value = "/data/history")
    public Object queryHistory(HttpServletRequest request,
                               @RequestParam("begin") String begin,
                               @RequestParam("end") String end) {
        if (!IPTool.isInnerNetwork(request)) {
            return "not accessible!";
        }
        return lgSurveyJdbc.queryByTime(DateTool.ymdString2unixTimestamp(begin), DateTool.ymdString2unixTimestamp(end));
    }

    @GetMapping(value = "/data/physique")
    public Object queryPhysique(@RequestParam("idCard") String idCard) {
        return lgSurveyService.queryPhysique(idCard);
    }

    @GetMapping(value = "/data/mental")
    public Object queryMental(@RequestParam("idCard") String idCard) {
        return lgSurveyService.queryMental(idCard);
    }
}
