package com.pcl.healthism.bussiness.common.service.rest.impl;

import com.pcl.healthism.bussiness.common.service.ModuleType;
import com.pcl.healthism.bussiness.common.service.rest.RestMessage;
import com.pcl.healthism.bussiness.common.service.rest.RestMessageHandler;
import com.pcl.healthism.bussiness.common.service.rest.RestRequest;
import com.pcl.healthism.bussiness.common.service.rest.RestService;
import com.pcl.healthism.bussiness.common.service.user.User;
import com.pcl.healthism.bussiness.common.service.user.UserService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
class RestServiceImpl implements RestService {

    private Map<ModuleType, RestMessageHandler> handlerMap = new HashMap<>();

    public RestServiceImpl(List<RestMessageHandler> messageHandlerList) {
        for (RestMessageHandler handler : messageHandlerList) {
            this.handlerMap.put(handler.moduleType(), handler);
        }
    }

    @Override
    public Object process(RestRequest request) {
        RestMessage message = transform(request);
        return handlerMap.get(ModuleType.from(request.getModule())).handle(message);
    }

    private RestMessage transform(RestRequest request) {
        User user = UserService.getUser(request.getUserId());
        return new RestMessage(request.getFunc(), request.getModule(), user, request.getData());
    }
}
