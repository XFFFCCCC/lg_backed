package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.ManagerMessagePO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ManagerMessageMapper {
    int insert(ManagerMessagePO messagePO);

    int update(ManagerMessagePO messagePO);

    List<ManagerMessagePO> query(@Param("managerId") String managerId, @Param("userId") String userId, @Param("start") Long start, @Param("end") Long end);

    List<ManagerMessagePO> queryPosted(@Param("managerId") String managerId, @Param("userId") String userId, @Param("posted") int posted);
}
