package com.pcl.healthism.web.controller;


import com.pcl.healthism.bussiness.survey.cdc.CdcAnswer;
import com.pcl.healthism.bussiness.survey.cdc.CdcService;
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

    @GetMapping(value = "/survey/habit")
    public Object queryHabit(@RequestParam("idCard") String idCard) {
        return cdcService.queryHabit(idCard);
    }

    @GetMapping(value = "/survey/sleep")
    public Object querySleep(@RequestParam("idCard") String idCard) {
        return cdcService.querySleep(idCard);
    }
}
