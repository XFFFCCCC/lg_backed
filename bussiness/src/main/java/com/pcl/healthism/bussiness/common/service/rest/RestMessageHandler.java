package com.pcl.healthism.bussiness.common.service.rest;

import com.pcl.healthism.bussiness.common.service.ModuleType;

public interface RestMessageHandler {

    /**
     * 标识这个路由器类型，
     */
    ModuleType moduleType();

    Object handle(RestMessage message);
}
