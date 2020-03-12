package com.pcl.healthism.dao.mapper;

import com.pcl.healthism.dao.po.FoodEatenLogPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FoodEatenLogMapper {

    int insert(FoodEatenLogPO foodEatenLogPO);

    FoodEatenLogPO queryWithMessageId(@Param("id") long messageId);

    List<FoodEatenLogPO> queryWithGps(@Param("userId") String userId,
                                      @Param("beiginTimeMilis") Long beginTimeMilis,
                                      @Param("endTimeMilis") Long endTimeMilis,
                                      @Param("lantitude") Double lantitude,
                                      @Param("longitude") Double longitude,
                                      @Param("meters") Integer meters);

    int update(@Param("id") int id, @Param("star") int star, @Param("weight") int weight);

    int updateDesc(@Param("id") long id, @Param("url") String url);

    FoodEatenLogPO queryLatest(@Param("userId") String userId);

    /**
     * 软删除，标记删除
     */
    int delete(@Param("id") int id);

}
