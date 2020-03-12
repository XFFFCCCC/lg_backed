package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.UserMessagePO;
import com.pcl.healthism.dao.po.UserMessageStatisticPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMessageMapper {

    int insert(UserMessagePO userMessage);

    int update(UserMessagePO userMessage);

    UserMessagePO queryOne(@Param("id") long id);

    List<UserMessagePO> query( @Param("userId") String userId, @Param("start") Long start, @Param("end") Long end);

    List<UserMessageStatisticPO> statistic();

    List<UserMessageStatisticPO> statisticDoctor();
}
