package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.LgSurveyRecordHistoryPO;
import org.apache.ibatis.annotations.Param;

public interface LgSurveyRecordHistoryMapper {

    int insert(LgSurveyRecordHistoryPO item);

    LgSurveyRecordHistoryPO queryLatest(@Param("idCard") String idCard, @Param("surveyId") Integer surveyId);

}
