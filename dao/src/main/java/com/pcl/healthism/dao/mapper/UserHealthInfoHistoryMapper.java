package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.UserHealthInfoHistoryPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserHealthInfoHistoryMapper {

    int insert(UserHealthInfoHistoryPO historyPO);

    List<UserHealthInfoHistoryPO> query(@Param("userId") String userId, @Param("type") String type);
}
