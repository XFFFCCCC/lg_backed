package com.pcl.healthism.bussiness.wxmp.common.service;

import com.pcl.healthism.bussiness.common.config.RobotConfig;
import com.pcl.healthism.bussiness.common.tools.DateTool;
import com.pcl.healthism.dao.mapper.UserReportMappper;
import com.pcl.healthism.dao.po.UserReportPO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WxUserHealthReportService {

    private final UserReportMappper userReportMappper;
    private final RobotConfig robotConfig;

    public Report getDailyReport(String userId) {
        LocalDateTime now = LocalDateTime.now();
        List<UserReportPO> reportPOS =
                userReportMappper.queryDailyReport(userId, DateTool.toYYYYMMDD(now));
        if (reportPOS.isEmpty()) {
            now = now.minusDays(1L);
            reportPOS = userReportMappper.queryDailyReport(userId, DateTool.toYYYYMMDD(now));
        }
        if (reportPOS.isEmpty()) {
            return new Report(false, "未查询到您最近一天的健康报告，请确认是否进行健康记录(报告每十分钟更新生成)" , "", "");
        }
        String date = DateTool.toYMDstr(now);
        return new Report(true, "请点击查看您的私人定制健康报告：" + date , date,
                reportPOS.get(0).getReportUrl());
    }

    public Report  getWeeklyReport(String userId) {
        LocalDateTime end = LocalDateTime.now();
        if (end.getHour() < 22) {
            end = end.minusDays(1L);
        }
        LocalDateTime start = end.minusDays(6L);
        List<UserReportPO> reportPOS =
                userReportMappper.queryWeekReport(userId, DateTool.toYYYYMMDD(start), DateTool.toYYYYMMDD(end));
        if (reportPOS.isEmpty()) {
            return new Report(false, "未查询到您最近一周的健康周报，周报需记录满一个星期才会生成" , "", "");
        }
        UserReportPO report = reportPOS.get(0);
        String date = toYmd(report.getBeginDate()) + "~" + toYmd(report.getEndDate());
        return new Report(true, "请点击查看您的私人定制健康周报：" + date , date,
                report.getReportUrl());
    }

    private  String toYmd(int ymd) {
        return String.format("%4d-%02d-%02d", ymd/10000, (ymd/100)%100, ymd%100);
    }

    @Data
    @AllArgsConstructor
    public static class Report {
        private boolean exist;
        private String desc;
        private String date;
        private String url;
    }
}
