package com.pcl.healthism.bussiness.common.service.robot;

import cn.wildfirechat.pojos.SendMessageData;

/**
 * 机器人消息处理接口，实现它路由消息到各个功能模块
 */
public interface RobotService {
    void processMessage(SendMessageData messageData);
}
