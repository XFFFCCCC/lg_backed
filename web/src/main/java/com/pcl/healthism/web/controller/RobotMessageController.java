package com.pcl.healthism.web.controller;

import cn.wildfirechat.pojos.SendMessageData;
import com.pcl.healthism.bussiness.common.service.rest.RestRequest;
import com.pcl.healthism.bussiness.common.service.rest.RestService;
import com.pcl.healthism.bussiness.common.service.robot.RobotService;
import com.pcl.healthism.bussiness.common.tools.JsonTool;
import com.pcl.healthism.web.controller.dto.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hospital")
public class RobotMessageController {

    private final static Logger LOG = LoggerFactory.getLogger(RobotMessageController.class);

    @Autowired
    private RobotService robotService;

    @Autowired
    private RestService restService;

    @PostMapping(value = "/recvmsg", produces = "application/json;charset=UTF-8")
    public Object sendCode(@RequestBody SendMessageData messageData) {
        LOG.info("received one message from im server,{}", JsonTool.serialize(messageData));
        robotService.processMessage(messageData);
        return Response.success(null);
    }

    @PostMapping(value = "/sendmessage", produces = "application/json;charset=UTF-8")
    public Object sendMessage(@RequestBody RestRequest request) {
        LOG.info("receive message ,body = {}", request);
        String data = JsonTool.serialize(restService.process(request));
        return Response.success(data);
    }



}
