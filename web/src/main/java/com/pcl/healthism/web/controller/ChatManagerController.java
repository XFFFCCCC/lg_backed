package com.pcl.healthism.web.controller;

import com.pcl.healthism.bussiness.manager.dto.*;
import com.pcl.healthism.bussiness.common.service.robot.ImService;
import com.pcl.healthism.bussiness.manager.UserManagerService;
import com.pcl.healthism.bussiness.manager.dto.login.LoginRequest;
import com.pcl.healthism.bussiness.manager.LoginService;
import com.pcl.healthism.bussiness.manager.dto.login.LoginResult;
import com.pcl.healthism.web.controller.dto.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", allowCredentials = "true")
@RestController
@RequestMapping("/hospital/chat")
public class ChatManagerController {
    private final static Logger LOG = LoggerFactory.getLogger(ChatManagerController.class);

    @Autowired
    private UserManagerService userManagerService;

    @Autowired
    private LoginService loginService;

    @PostMapping("/user/login")
    public Object login(@RequestBody LoginRequest request) {
        LoginResult result = loginService.login(request);
        if (result == LoginResult.FAILED) {
            return Response.fail("login failed");
        }
        return Response.success(result);
    }

    @GetMapping(value = "/users", produces = "application/json;charset=UTF-8")
    public Object users() {
        return Response.success(userManagerService.getUsers());
    }

    @GetMapping(value = "/user/messages", produces = "application/json;charset=UTF-8")
    public Object userMessage(UserMessageRequest request) {
        LOG.info("receive message ,body = {}", request);
        return Response.success(userManagerService.getUserMessage(request));
    }

    @PostMapping(value = "/user/foodrecord", produces = "application/json;charset=UTF-8")
    public Object userFoodRecord(@RequestBody FoodRecord request) {
        LOG.info("receive message ,body = {}", request);
        return Response.success(userManagerService.editRecord(request));
    }

    @PostMapping(value = "/user/replay", produces = "application/json;charset=UTF-8")
    public Object userReplay(@RequestBody ManagerReply request) {
        LOG.info("receive message ,body = {}", request);
        return Response.success(userManagerService.replyUser(request));
    }

    @PostMapping(value = "/user/deleatenlog", produces = "application/json;charset=UTF-8")
    public Object deleteEatenLog(@RequestBody DelEatenLogRequest request) {
        LOG.info("receive message ,body = {}", request);
        return Response.success(userManagerService.deleteEatenLog(request));
    }

    @GetMapping(value = "/user/eatenLog")
    public Object userEatenLog(EatenLogRequest request) {
        LOG.info("receive message ,body = {}", request);
        return Response.success(userManagerService.getUserEatenLog(request));
    }

    @GetMapping(value = "/user/summary")
    public Object userHealthSummary(@RequestParam("userId") String userId) {
        return Response.success(userManagerService.userHealthSummary(userId));
    }

    @GetMapping(value = "/user/personinfo")
    public Object personInfo(@RequestParam("userId") String userId) {
        return Response.success(userManagerService.personInfo(userId));
    }

    @GetMapping(value = "/user/foodlogs")
    public Object foodLogs() {
        return Response.success(userManagerService.allFoodLogs());
    }

    @GetMapping(value = "/user/healthlogs")
    public Object userHealthLogs() {
        return Response.success(userManagerService.allHealthInfo());
    }

    @GetMapping(value = "/user/file")
    public Object sendFile() {
        ImService.sendFile("RZTIRIUU", "http://210.22.22.136:8801/hospital/static/pdf/xx.pdf", 73181);
        return "success";
    }
}
