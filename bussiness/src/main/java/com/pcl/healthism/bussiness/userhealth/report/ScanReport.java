package com.pcl.healthism.bussiness.userhealth.report;

import com.pcl.healthism.bussiness.common.config.RobotConfig;
import com.pcl.healthism.bussiness.common.tools.FileTool;
import com.pcl.healthism.dao.mapper.UserReportMappper;
import com.pcl.healthism.dao.po.UserReportPO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ScanReport {
    private String sourceReportDirectory;
    private String webPdfDir;

    private final UserReportMappper reportMappper;
    private final RobotConfig config;
    private final static Pattern DAYPATTERN = Pattern.compile("^day_(?<user>\\S+)_(?<time>\\d{4}-\\d{2}-\\d{2})");
    private final static Pattern WEEKPATTERN = Pattern.compile("^week_(?<user>\\S+)_(?<start>\\d{4}-\\d{2}-\\d{2})_(?<end>\\d{4}-\\d{2}-\\d{2})");

    @PostConstruct
    public void  init() {
        String userDir = System.getProperty("user.dir").replace("\\","/");
        webPdfDir = "/data/webapps/static/health/pdf/";
        this.sourceReportDirectory = config.getReportDir();
    }

    void scanReportAndSave() {
        File reportDir = new File(sourceReportDirectory);
        if (!reportDir.exists() || !reportDir.isDirectory()) {
            return;
        }
        File [] files = reportDir.listFiles();
        if (files == null) {
            return;
        }
        List<File> pdfs = Arrays.stream(files)
                .filter(f -> f.getName().endsWith(".pdf"))
                .collect(Collectors.toList());

        List<DayFile> dayPdfs = new ArrayList<>();
        List<WeekFile> weekPdfs = new ArrayList<>();

        for (File file : pdfs) {
            Matcher matcher = DAYPATTERN.matcher(file.getName());
            if ( matcher.find()) {
                dayPdfs.add(new DayFile(matcher.group("user"), matcher.group("time"), file));
                continue;
            }
            matcher = WEEKPATTERN.matcher(file.getName());
            if ( matcher.find()) {
                weekPdfs.add(new WeekFile(matcher.group("user"), matcher.group("start"), matcher.group("end"), file));
            }
        }

        saveDayPdfs(dayPdfs);
        saveWeekPdfs(weekPdfs);
    }

    private void saveDayPdfs(List<DayFile> dayFiles) {
        if (dayFiles.isEmpty()) {
            return;
        }
        for (DayFile dayFile : dayFiles) {
            int date = Integer.valueOf(dayFile.getDate().replace("-", ""));
            final String userId= dayFile.getUserId();
            List<UserReportPO> reportPOS = reportMappper.queryDailyReport(userId, date);
            String filePath = dayFile.getFile().getPath().replace("\\", "/");
            if (reportPOS.isEmpty()) {
                UserReportPO reportPO = new UserReportPO();
                reportPO.setUserId(userId);
                reportPO.setReportUrl(getReportUrl(filePath));
                reportPO.setBeginDate(date);
                reportPO.setEndDate(date);
                reportPO.setModTimestampMils(System.currentTimeMillis());
                reportPO.setType(1);
                reportMappper.insert(reportPO);
                copyToWeb(filePath);
            } else {
                UserReportPO reportPO = reportPOS.get(0);
                long lastModify = dayFile.getFile().lastModified();
                if (lastModify > reportPO.getModTimestampMils()) { //文件有变动则重新覆盖
                    copyToWeb(filePath);
                    reportPO.setModTimestampMils(System.currentTimeMillis());
                    reportMappper.update(reportPO);
                }
            }
        }
    }

    private String getReportUrl(String filePath) {
        String fileName = filePath.substring(filePath.lastIndexOf("/")+1);
        return config.getDomain() + "/static/health/pdf/" + fileName;
    }

    private void copyToWeb(String filePath) {
        String fileName = filePath.substring(filePath.lastIndexOf("/")+1);
        FileTool.copyFile(filePath, webPdfDir + fileName);
    }

    private void saveWeekPdfs(List<WeekFile> weekFiles) {
        if(weekFiles.isEmpty()) {
            return;
        }
        for (WeekFile weekFile : weekFiles) {
            int start = Integer.valueOf(weekFile.getStartDate().replace("-", ""));
            int end = Integer.valueOf(weekFile.getEndDate().replace("-", ""));
            final String userId= weekFile.getUserId();
            List<UserReportPO> reportPOS = reportMappper.queryWeekReport(userId, end, end);
            String filePath = weekFile.getFile().getPath().replace("\\", "/");
            if (reportPOS.isEmpty()) {
                UserReportPO reportPO = new UserReportPO();
                reportPO.setUserId(userId);
                reportPO.setReportUrl(getReportUrl(filePath));
                reportPO.setBeginDate(start);
                reportPO.setEndDate(end);
                reportPO.setModTimestampMils(System.currentTimeMillis());
                reportPO.setType(2);
                reportMappper.insert(reportPO);
                copyToWeb(filePath);
            } else {
                UserReportPO reportPO = reportPOS.get(0);
                long lastModify = weekFile.getFile().lastModified();
                if (lastModify > reportPO.getModTimestampMils()) { //文件有变动则重新覆盖
                    copyToWeb(filePath);
                    reportPO.setModTimestampMils(System.currentTimeMillis());
                    reportMappper.update(reportPO);
                }
            }
        }
    }

    private static class DayFile {
        private String userId;
        private String date;
        private File file;

        DayFile(String userId, String date, File file) {
            this.userId = userId;
            this.date = date;
            this.file = file;
        }

        public String getUserId() {
            return userId;
        }

        public String getDate() {
            return date;
        }

        public File getFile() {
            return file;
        }
    }

    private static class WeekFile {
        private String userId;
        private String startDate;
        private String endDate;
        private File file;

        WeekFile(String userId, String startDate, String endDate, File file) {
            this.userId = userId;
            this.startDate = startDate;
            this.endDate = endDate;
            this.file = file;
        }

        public String getUserId() {
            return userId;
        }

        public String getStartDate() {
            return startDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public File getFile() {
            return file;
        }
    }

}


