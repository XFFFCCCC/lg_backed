package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.LgSurveyRecordPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface LgSurveyRecordMapper {

    LgSurveyRecordPO query(@Param("idCard") String idCard, @Param("surveyId") int surveyId);

    LgSurveyRecordPO queryWithOpenId(@Param("openId") String openId, @Param("surveyIds") List<Integer> surveyIds);

    int insert(LgSurveyRecordPO item);

    int update(LgSurveyRecordPO item);

    int delete(@Param("idCard") String idCard, @Param("surveyId") int surveyId);


}
