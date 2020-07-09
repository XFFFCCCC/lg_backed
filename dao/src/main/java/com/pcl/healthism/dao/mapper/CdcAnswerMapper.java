package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.CdcAnswerPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CdcAnswerMapper {

    int insert(CdcAnswerPO item);

    CdcAnswerPO query(@Param("id") long id);


    List<CdcAnswerPO> queryByUserId(@Param("openId") long openId);

    CdcAnswerPO queryLatest(@Param("idCard") String idCard, @Param("surveyId") int surveyId);
}
