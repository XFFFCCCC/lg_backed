package com.pcl.healthism.dao.mongodb.mapper;

import com.pcl.healthism.dao.mongodb.po.HealthDataPO;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface HealthDataMapper extends MongoRepository<HealthDataPO, String> {

}
