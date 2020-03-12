package com.pcl.healthism.bussiness.userhealth.healthdata;

import com.pcl.healthism.bussiness.userhealth.healthdata.dto.HealthDataRequest;
import com.pcl.healthism.dao.mongodb.po.HealthDataPO;

import java.util.List;

public interface HealthDataService {
    void setHealthData(HealthDataRequest request);
    List<HealthDataPO> findUserHealthData(HealthDataRequest request);
}
