package com.pcl.healthism.web.controller;

import com.pcl.healthism.bussiness.event.EventRecordRequest;
import com.pcl.healthism.bussiness.event.EventService;
import com.pcl.healthism.bussiness.usercenter.UserCenterService;
import com.pcl.healthism.bussiness.usercenter.dto.UserModifyRequest;
import com.pcl.healthism.bussiness.userhealth.dto.UserUpdateRequest;
import com.pcl.healthism.bussiness.userhealth.UserHealthService;
import com.pcl.healthism.bussiness.wxmp.common.service.AccessTokenService;
import com.pcl.healthism.web.controller.dto.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.mp.bean.result.WxMpOAuth2AccessToken;
import org.springframework.web.bind.annotation.*;

@Slf4j
@CrossOrigin(origins = "*", allowCredentials = "true")
@RestController
@RequestMapping("/hospital/wx/frontend/{appid}")
@RequiredArgsConstructor
public class WxMpController {

    private final EventService eventService;
    private final UserCenterService userCenterService;
    private final UserHealthService userHealthService;
    private final AccessTokenService accessTokenService;


    @GetMapping("/accesstoken")
    public Object accessToken(@RequestParam("code") String code) {
        WxMpOAuth2AccessToken token = accessTokenService.getToken(code);
        if (token == AccessTokenService.EMPTY) {
            return Response.fail("didn't find token with" + code);
        }
        return Response.success(token);
    }

//    @GetMapping("/queryreport")
//    public Object queryReport(ReportRequest reportRequest) {
//        String result = mpFrontService.queryReport(reportRequest);
//        if (Strings.isNullOrEmpty(result)) {
//            return Response.fail("wrong param");
//        }
//        return Response.success(result);
//    }

    @PostMapping("/add/activity")
    public Object addEvent(@RequestBody EventRecordRequest request) {
        try {
            String result = eventService.add(request);
            if (result.equals("ok")) {
                return Response.success("ok");
            }
        } catch (Exception e) {
            log.error("process add activity error, request={}", request, e);
        }
        return Response.fail("failed");
    }

    @PostMapping("/recordhealthinfo")
    public Object recordHealthInfo(@RequestBody UserUpdateRequest request) {
        if (userHealthService.updateHealthInfo(request)) {
            return Response.success("ok");
        }
        return Response.fail("update failed");
    }

    @PostMapping("/modphone")
    public Object modPhone(@RequestBody UserModifyRequest request) {
        if (userCenterService.modPhone(request)) {
            return Response.success("ok");
        }
        return Response.fail("update failed");
    }

    @GetMapping("/gethealthinfo")
    public Object queryHealthInfo(@RequestParam("openId") String openId) {
        return Response.success(userHealthService.queryHealth(openId));
    }

    @GetMapping("/userinfo")
    public Object userInfo(@RequestParam("openId") String openId) {
        Object result = userCenterService.userInfo(openId);
        if (null == result) {
            return Response.fail("didn't find user with" + openId);
        }
        return Response.success(result);
    }

}
