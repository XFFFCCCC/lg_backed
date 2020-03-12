package com.pcl.healthism.bussiness.common.service.robot.impl;

import com.pcl.healthism.bussiness.common.service.ModuleType;
import com.pcl.healthism.bussiness.common.service.robot.AppRequest;
import com.pcl.healthism.bussiness.common.service.robot.AppResponse;
import com.pcl.healthism.bussiness.common.service.robot.RobotMessageHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DefaultUnknownMessageHandler implements RobotMessageHandler {

    private static final Logger LOG = LoggerFactory.getLogger(RobotServiceImpl.class);

    @Override
    public ModuleType moduleType() {
        return ModuleType.UNKNOWN;
    }

    @Override
    public void handle(AppRequest request, AppResponse response) {
        LOG.error("receive unknown moudle message, {}", request);
    }

}
