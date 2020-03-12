package com.pcl.healthism.bussiness.common.service.robot;

import cn.wildfirechat.common.ErrorCode;
import cn.wildfirechat.pojos.*;
import cn.wildfirechat.sdk.ChatConfig;
import cn.wildfirechat.sdk.RobotService;
import cn.wildfirechat.sdk.UserAdmin;
import cn.wildfirechat.sdk.model.IMResult;
import cn.wildfirechat.sdk.utilities.AdminHttpUtils;
import com.pcl.healthism.bussiness.common.config.RobotConfig;
import com.pcl.healthism.bussiness.common.tools.JsonTool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//@Component ,停用
public class ImService {

    private static RobotConfig robotConfig;
    private static Logger logger = LoggerFactory.getLogger(ImService.class);

    public ImService(RobotConfig config) {
        robotConfig = config;
        AdminHttpUtils.init("http://127.0.0.1:18080", robotConfig.getImSecret());
        ChatConfig.initRobot(robotConfig.getImUrl(), robotConfig.getImId(), robotConfig.getImSecret());
        initCreateRobot();
    }

    private void initCreateRobot() {
        InputCreateRobot createRobot = new InputCreateRobot();
        createRobot.setUserId(robotConfig.getImId());
        createRobot.setName(robotConfig.getImName());
        createRobot.setDisplayName("守護者");
        createRobot.setSecret(robotConfig.getImSecret());
        createRobot.setCallback("http://127.0.0.1:8881/hospital/recvmsg");
        try {
            IMResult<OutputCreateRobot> resultCreateRobot = UserAdmin.createRobot(createRobot);
            if (resultCreateRobot != null && resultCreateRobot.getErrorCode() == ErrorCode.ERROR_CODE_SUCCESS) {
                logger.info("Create robot {} success" , resultCreateRobot.getResult().getUserId());
            } else {
                logger.error("create robot failure, msg={}, code={}", resultCreateRobot.getMsg(), resultCreateRobot.getCode() );
            }
        } catch (Exception e) {
            logger.error("create robot failure", e);
        }
    }

    public static void sendFile(String userId, String url, long size) {
        Conversation conversation = new Conversation();
        conversation.setTarget(userId);
        conversation.setType(0); // 私有消息类型
        conversation.setLine(0); // 默认线路

        MessagePayload payload = new MessagePayload();
        payload.setType(5); // 返回的固定为文本内容
        payload.setRemoteMediaUrl(url);
        payload.setPushContent(size + "");  //文件size
        payload.setSearchableContent(url.substring(url.lastIndexOf("/") + 1));
        payload.setMediaType(4);
        try {
            IMResult<SendMessageResult> result = RobotService.sendMessage(robotConfig.getImId(), conversation, payload);
            logger.debug("send back to im server result,{}", result);
        } catch (Exception e){
            throw new IllegalStateException("send file to im server error", e);
        }
    }

    public static void sendMessage(String userId, ModuleMessage data) {
        Conversation conversation = new Conversation();
        conversation.setTarget(userId);
        conversation.setType(0); // 私有消息类型
        conversation.setLine(0); // 默认线路

        MessagePayload payload = new MessagePayload();
        payload.setType(1); // 返回的固定为文本内容
        payload.setSearchableContent(JsonTool.serialize(data));
        try {
            IMResult<SendMessageResult> result = RobotService.sendMessage(robotConfig.getImId(), conversation, payload);
            logger.debug("send back to im server result,{}", result);
        } catch (Exception e){
            throw new IllegalStateException("send message to im server error", e);
        }
    }
}
