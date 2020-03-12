package com.pcl.healthism.bussiness.common.service.robot;

import com.pcl.healthism.bussiness.common.service.ModuleType;

/**
 * 机器人消息处理器，实现该接口的类，将会自动完成路由到对应
 */
public interface RobotMessageHandler {

    /**
     * 标识这个路由器类型，
     */
    ModuleType moduleType();

    void handle(AppRequest request, AppResponse response);


}
