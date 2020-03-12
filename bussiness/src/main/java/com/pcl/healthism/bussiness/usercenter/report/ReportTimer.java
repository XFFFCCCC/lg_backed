package com.pcl.healthism.bussiness.usercenter.report;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import java.util.concurrent.Executor;

@Component
@Configuration
@EnableScheduling
@Slf4j
public class ReportTimer {

    private final SendUserReport sendUserReport;

    private final ScanReport scanReport;

    public ReportTimer(SendUserReport sendUserReport, ScanReport scanReport) {
        this.sendUserReport = sendUserReport;
        this.scanReport = scanReport;
    }


    /**
     * 每天21点发送日报
     */
    //@Scheduled(cron = "0 30 21 * * ?")
    private void sendUserDailyReport() {
        log.info("send user daily report");
        sendUserReport.sendUserDailyReport();;
    }

    /**
     * 周周日10点发送周报
     */
    //@Scheduled(cron = "0 0 10 * * 0")
    private void sendUserWeeklyReport() {
        log.info("send user weekly report");
        sendUserReport.sendUserWeekReport();
    }

    @Scheduled(cron = "0 */1 * * * *")
    private void scanUserReports() {
        scanReport.scanReportAndSave();
    }

    @Bean
    public Executor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(2);
        executor.setMaxPoolSize(2);
        executor.setQueueCapacity(100);
        executor.initialize();
        executor.setTaskDecorator( l ->
                ()  -> {
                    try {
                        l.run();
                    } catch (Exception e) {
                        log.error("execute schedule task error", e);
                    }
                }
        );
        return executor;
    }
}
