package com.pcl.healthism.web.controller;


import com.pcl.healthism.bussiness.survey.temp.CdcAnswer;
import com.pcl.healthism.bussiness.survey.temp.CdcService;
import com.pcl.healthism.web.controller.dto.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/hospital/cdc")
@RequiredArgsConstructor
@RestController
@CrossOrigin(origins = "*", allowCredentials = "true")
@Slf4j
public class CdcController {
    private final CdcService cdcService;

    @PostMapping("/survey/answer")
    public Object queryUserInfo(@RequestBody CdcAnswer cdcAnswer) {
        return Response.success(cdcService.submitAnswer(cdcAnswer));
    }
}
