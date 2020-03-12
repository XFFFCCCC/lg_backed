package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.UserHealthInfoPO;
import org.apache.ibatis.annotations.Param;

public interface UserHealthInfoMapper {

    int insert(UserHealthInfoPO userHealthInfoPO);

    UserHealthInfoPO query(@Param("userId") String userId);

    int update(UserHealthInfoPO userHealthInfoPO);
}
