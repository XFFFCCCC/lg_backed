package com.pcl.healthism.bussiness.common.service.robot.impl;

import cn.wildfirechat.pojos.Conversation;
import cn.wildfirechat.pojos.MessagePayload;
import cn.wildfirechat.pojos.SendMessageData;
import cn.wildfirechat.proto.ProtoConstants;
import com.pcl.healthism.bussiness.common.config.RobotConfig;
import com.pcl.healthism.bussiness.common.service.ModuleType;
import com.pcl.healthism.bussiness.common.service.robot.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class RobotServiceImpl implements RobotService {

    private static Logger logger = LoggerFactory.getLogger(RobotServiceImpl.class);
    private final RobotConfig robotConfig;
    private Map<ModuleType, RobotMessageHandler> handlerMap = new HashMap<>();
    private List<AsyncRobotInterceptor> asyncRobotInterceptors = new ArrayList<>();
    private static final Logger LOG = LoggerFactory.getLogger(RobotServiceImpl.class);
    private ExecutorService asyncInterceptorProcessPool = Executors.newFixedThreadPool(4);

    public RobotServiceImpl(RobotConfig robotConfig, List<RobotMessageHandler> handlers, List<AsyncRobotInterceptor> asyncRobotInterceptors) {
        this.robotConfig = robotConfig;
        if (handlers != null && !handlers.isEmpty()) {
            for (RobotMessageHandler handler : handlers) {
                handlerMap.put(handler.moduleType(), handler);
            }
        }

        if (asyncRobotInterceptors != null) {
            this.asyncRobotInterceptors = asyncRobotInterceptors;
        }
    }

    @Override
    public void processMessage(SendMessageData messageData) {
        // 只关注特定的消息，其他的丢弃
        if (discard(messageData)) {
            LOG.info("discard one message, {}", messageData);
            return;
        }

        AppRequest appMessage = MessageTransformer.from(messageData);
        AppResponse appResponse = new AppResponse(appMessage);
        //异步拦截处理消息，兜底异常
        asyncInterceptorMessage(appMessage);

        ////路由到对应模块去处理，例如food相关的交给food，event相关的交给event，etc
        handlerMap.get(ModuleType.from(appMessage.getModule()))
                .handle(appMessage, appResponse);
    }

    private void asyncInterceptorMessage(AppRequest request) {
        for (AsyncRobotInterceptor interceptor : asyncRobotInterceptors) {
            asyncInterceptorProcessPool.submit(() -> {
                try {
                    interceptor.invoke(request);
                } catch (Exception e) {
                    logger.error(interceptor + "process request error, request={}", request, e);
                }
            });
        }
    }

    /**
     * 是否需要丢弃消息
     */
    private boolean discard(SendMessageData messageData) {
        Conversation conversation = messageData.getConv();
        if (conversation.getType() == ProtoConstants.ConversationType.ConversationType_Private) {
            return false;
        }
        if (conversation.getType() == ProtoConstants.ConversationType.ConversationType_Group
                && messageData.getPayload() != null) {
            MessagePayload payload = messageData.getPayload();
            if (payload.getMentionedType() == 2) {
                return false;
            }
            return payload.getMentionedType() != 1
                    || payload.getMentionedTarget() == null
                    || !payload.getMentionedTarget().contains(robotConfig.getImId());
        }
        return true;
    }

}
