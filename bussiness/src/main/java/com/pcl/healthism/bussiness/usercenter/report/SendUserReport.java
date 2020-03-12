package com.pcl.healthism.bussiness.usercenter.report;

import com.pcl.healthism.bussiness.common.config.RobotConfig;
import com.pcl.healthism.bussiness.common.tools.DateTool;
import com.pcl.healthism.bussiness.common.tools.FileTool;
import com.pcl.healthism.dao.mapper.UserReportMappper;
import com.pcl.healthism.dao.po.UserReportPO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SendUserReport {

    private final UserReportMappper reportMappper;
    private final RobotConfig robotConfig;
    private String webPdfDir;

    @PostConstruct
    private void init() {
        String userDir = System.getProperty("user.dir").replace("\\","/");
        webPdfDir = userDir + "/data/static/pdf/";
    }

    void sendUserDailyReport() {
        int date = DateTool.toYYYYMMDD(LocalDateTime.now());
        List<UserReportPO> reportPOS = reportMappper.queryDailyReport(null, date);
        for (UserReportPO userReportPO : reportPOS) {
            sendOneReport(userReportPO, "请查收您的智能健康日报");
        }
    }

    private void sendOneReport(UserReportPO userReportPO, String text) {
        final String sourceFile = userReportPO.getReportUrl();
        final String fileName = sourceFile.substring(sourceFile.lastIndexOf("/")+1);
        String targetFile =  webPdfDir + fileName;
        long size = FileTool.copyFile(sourceFile, targetFile);
    }

    private String formatUrl(String  fileName) {
        return robotConfig.getDomain() + "/hospital/static/pdf/" + fileName;
    }

    void sendUserWeekReport() {
        int date = DateTool.toYYYYMMDD(LocalDateTime.now());
        List<UserReportPO> reportPOS = reportMappper.queryWeekReport(null, date, date);
        for (UserReportPO userReportPO : reportPOS) {
            sendOneReport(userReportPO, "请查收您的智能健康周报");
        }
    }
}
