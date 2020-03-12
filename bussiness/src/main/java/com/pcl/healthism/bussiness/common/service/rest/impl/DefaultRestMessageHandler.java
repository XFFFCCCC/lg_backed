package com.pcl.healthism.bussiness.common.service.rest.impl;

import com.pcl.healthism.bussiness.common.service.ModuleType;
import com.pcl.healthism.bussiness.common.service.rest.RestMessage;
import com.pcl.healthism.bussiness.common.service.rest.RestMessageHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
class DefaultRestMessageHandler implements RestMessageHandler {
    private static final Logger LOG = LoggerFactory.getLogger(DefaultRestMessageHandler.class);

    @Override
    public ModuleType moduleType() {
        return ModuleType.UNKNOWN;
    }

    @Override
    public Object handle(RestMessage message) {
        LOG.warn("unknown module message received:{}", message);
        return "unknown module message";
    }
}
