package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.WxUserSessionPO;
import org.apache.ibatis.annotations.Param;

public interface WxUserSessionMapper {

    int insert(WxUserSessionPO item);

    int update(WxUserSessionPO item);

    WxUserSessionPO query(@Param("userId") String userId);


}
