package com.pcl.healthism.bussiness.survey.lg.gateway;

import com.pcl.healthism.bussiness.survey.lg.dto.LgQueryRequest;

public interface LgUserInfo {
    String submit(LgQueryRequest param);
}
