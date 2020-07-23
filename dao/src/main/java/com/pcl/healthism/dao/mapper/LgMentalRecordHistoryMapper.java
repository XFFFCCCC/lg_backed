package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.LgMentalRecordHistoryPO;
import org.apache.ibatis.annotations.Param;

public interface LgMentalRecordHistoryMapper {

    int insert(LgMentalRecordHistoryPO item);

    LgMentalRecordHistoryPO queryLatest(@Param("idCard") String idCard, @Param("surveyId") Integer surveyId);

}
