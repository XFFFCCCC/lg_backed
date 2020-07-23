package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.LgMentalRecordPO;
import org.apache.ibatis.annotations.Param;

public interface LgMentalRecordMapper {

    LgMentalRecordPO query(@Param("idCard") String idCard, @Param("surveyId") int surveyId);

    int insert(LgMentalRecordPO item);

    int update(LgMentalRecordPO item);

    int delete(@Param("idCard") String idCard, @Param("surveyId") int surveyId);


}
