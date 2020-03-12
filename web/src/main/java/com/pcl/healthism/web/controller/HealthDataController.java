package com.pcl.healthism.web.controller;

import com.pcl.healthism.bussiness.common.tools.JsonTool;
import com.pcl.healthism.bussiness.userhealth.healthdata.HealthDataAuth;
import com.pcl.healthism.bussiness.userhealth.healthdata.HealthDataService;
import com.pcl.healthism.bussiness.userhealth.healthdata.dto.HealthDataRequest;
import com.pcl.healthism.web.controller.dto.HealthDataResponse;

import com.pcl.healthism.web.controller.dto.Response;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@CrossOrigin(origins = "*", allowCredentials = "true")
@RestController
@RequestMapping("/hospital")

public class HealthDataController {
    private final static Logger LOG = LoggerFactory.getLogger(HealthDataController.class);

    @Autowired
    private HealthDataService healthDataService;
    @Autowired
    private HealthDataAuth healthDataAuth;

    @PostMapping(value = "/healthData", produces = "application/json;charset=UTF-8")
    public Object healthDataRecord(@RequestBody String request,
                                   @RequestHeader( value = "Acode", required = false) String aCode,
                                   @RequestHeader( value = "Auth", required = false) String auth) {
        LOG.info("receive message ,body = {}", request);
        try {
            //if(healthDataAuth.auth(aCode, request, auth)){
                healthDataService.setHealthData(
                        JsonTool.parse(request,HealthDataRequest.class));
                return HealthDataResponse.success();
//            }else {
//                log.debug("Auth Fail");
//                return HealthDataResponse.fail("Auth Fail");
//            }
        } catch (Exception e) {
            log.error("receive message error, request={}", request, e);
            return HealthDataResponse.fail("Abnormal Production");
        }
    }

    @PostMapping(value = "/findHealthData", produces = "application/json;charset=UTF-8")
    public Object findHealthDataRecord(@RequestBody String request) {
        LOG.info("receive message ,body = {}", request);
        return Response.success(healthDataService.findUserHealthData(
                                JsonTool.parse(request, HealthDataRequest.class)));
    }
}
