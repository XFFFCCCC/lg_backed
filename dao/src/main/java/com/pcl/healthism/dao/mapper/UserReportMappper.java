package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.UserReportPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserReportMappper {

    int insert(UserReportPO userReportPO);

    int update(UserReportPO userReportPO);

    List<UserReportPO> queryDailyReport(@Param("userId") String userId,  @Param("endDate") Integer endDate);

    List<UserReportPO> queryWeekReport(@Param("userId") String userId, @Param("startDate") Integer startDate,  @Param("endDate") Integer endDate);
}
