package com.pcl.healthism.bussiness.survey.lg;

import com.google.common.base.Preconditions;
import com.pcl.healthism.bussiness.common.tools.JsonTool;
import com.pcl.healthism.bussiness.common.tools.StringTool;
import com.pcl.healthism.bussiness.survey.lg.dto.LgSurveyRequest;
import com.pcl.healthism.bussiness.survey.lg.dto.LgSurveyResult;
import com.pcl.healthism.bussiness.survey.lg.dto.LoginResponse;
import com.pcl.healthism.bussiness.survey.lg.dto.OpenIdLoginRequest;
import com.pcl.healthism.dao.mapper.LgSurveyRecordMapper;
import com.pcl.healthism.dao.mapper.SurveyInfoMapper;
import com.pcl.healthism.dao.po.LgSurveyRecordPO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class LgSurveyService {

    private final LgSurveyRecordMapper recordMapper;
    private final SurveyInfoMapper surveyInfoMapper;
    private final static HashMap<String, Double> SCORE_TYPE = new HashMap<>();

    public LoginResponse login(LgSurveyRequest request) {
        if (!checkParams(request)) {
            return LoginResponse.FAILED;
        }
        LgSurveyRecordPO record = get(request);
        if (record != null) {
            Preconditions.checkState(request.getName().equals(record.getName()), "用户姓名不匹配");
            Preconditions.checkState(request.getMobile().equals(record.getMobile()), "用户手机号不匹配");
        }
        bindOpenId(request, record); //openID未绑定，则绑定
        if (record == null
                || StringTool.isEmpty(record.getPhysique())) {
            if (record == null) {
                add(request);
            }
            return new LoginResponse(true, false, request.getSurveyId(),
                request.getName(), request.getMobile(), request.getIdCard());
        }
        return new LoginResponse(true, true, request.getSurveyId(),
                request.getName(), request.getMobile(), request.getIdCard());
    }

    public LgSurveyResult query(LgSurveyRequest request) {
        LgSurveyRecordPO record = recordMapper.query(request.getIdCard(), request.getSurveyId());
        if (record == null || StringTool.isEmpty(record.getPhysique())) {
            return LgSurveyResult.EMPTY;
        }
        Map<String, Double> map = JsonTool.parse(record.getScoreJson(), SCORE_TYPE.getClass());
        return LgSurveyResult.from(record.getLogTimestampMils(), record.getPhysique(), map);
    }

    public LgSurveyResult queryPhysique(String idCard) {
        Preconditions.checkArgument(!StringTool.isEmpty(idCard) && idCard.length() == 18, "参数错误");
        LgSurveyRequest request = new LgSurveyRequest();
        request.setIdCard(idCard);
        request.setSurveyId(2);  //女性surveyId 为2
        int sexBit = idCard.charAt(16) - '0';
        if (sexBit % 2 == 1) request.setSurveyId(1); //男性surveyId 为1
        return query(request);
    }


    public LoginResponse loginWithOpenId(OpenIdLoginRequest request) {
        if (StringTool.isEmpty(request.getOpenId())
                || request.getSurveyIds() == null
                || request.getSurveyIds().size() == 0) {
            return LoginResponse.FAILED;
        }
        LgSurveyRecordPO recordPO =
                recordMapper.queryWithOpenId(request.getOpenId(), request.getSurveyIds());
        if (recordPO == null) {
            return LoginResponse.FAILED;
        }
        return new LoginResponse(true, !StringTool.isEmpty(recordPO.getPhysique()),
                recordPO.getSurveyId(), recordPO.getName(), recordPO.getMobile(), recordPO.getIdCard());
    }

    public String resetSurvey(LgSurveyRequest request) {
        int answerRows = surveyInfoMapper.delAnswers(request.getIdCard(), request.getSurveyId());
        return answerRows > 0 ? "ok" : "failed";
    }

    private void bindOpenId(LgSurveyRequest request, LgSurveyRecordPO record) {
        if (record != null
                && !StringTool.isEmpty(request.getOpenId())
                &&  StringTool.isEmpty(record.getOpenId())){
            record.setOpenId(request.getOpenId());
            recordMapper.update(record);
        }
    }

    private boolean checkParams(LgSurveyRequest request) {
        return !StringTool.isEmpty(request.getMobile());
    }


    private void add(LgSurveyRequest request) {
        Preconditions.checkArgument(!StringTool.isEmpty(request.getIdCard()), "身份证不能为空");
        Preconditions.checkArgument(!StringTool.isEmpty(request.getMobile()), "手机号不能为空");
        Preconditions.checkArgument(!StringTool.isEmpty(request.getName()), "用户名不能为空");

        LgSurveyRecordPO recordPO = new LgSurveyRecordPO();

        if (!StringTool.isEmpty(request.getOpenId())) {
            recordPO.setOpenId(request.getOpenId());
        }
        recordPO.setIdCard(request.getIdCard());
        recordPO.setMobile(request.getMobile());
        recordPO.setName(request.getName());
        recordPO.setSurveyId(request.getSurveyId());
        recordPO.setAddTimestampMils(System.currentTimeMillis());
        recordPO.setModTimestampMils(System.currentTimeMillis());
        recordMapper.insert(recordPO);
    }

    private LgSurveyRecordPO get(LgSurveyRequest request) {
        return recordMapper.query(request.getIdCard(), request.getSurveyId());
    }


}
