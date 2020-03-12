package com.pcl.healthism.bussiness.autoupdate;

import com.pcl.healthism.bussiness.common.config.RobotConfig;
import com.pcl.healthism.bussiness.common.service.ModuleType;
import com.pcl.healthism.bussiness.common.service.rest.RestMessage;
import com.pcl.healthism.bussiness.common.service.rest.RestMessageHandler;
import com.pcl.healthism.bussiness.common.tools.FileTool;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
public class AutoUpdateService implements RestMessageHandler {

    private ScheduledExecutorService schedule = Executors.newScheduledThreadPool(1);
    private volatile String latestFileName = "";
    private volatile String latestVersion = "";
    private String apkDir = "";
    private RobotConfig robotConfig;

    public AutoUpdateService(RobotConfig robotConfig) {
        this.robotConfig = robotConfig;
    }

    @PostConstruct
    private void init() {
        String userDir = System.getProperty("user.dir").replace("\\","/");
        apkDir = userDir + "/data/static/apk/";
        schedule.scheduleAtFixedRate(this::getLatestVersion, 0, 5, TimeUnit.MINUTES);
    }

    private void getLatestVersion() {
        List<String> fileNames = FileTool.listFileNames(apkDir);
        fileNames = fileNames.stream().filter(l -> l.endsWith(".apk")).collect(Collectors.toList());
        if (fileNames.isEmpty()) {
            return;
        }
        fileNames.sort(Comparator.reverseOrder());
        latestFileName = fileNames.get(0);
        latestVersion = fileNames.get(0).replace("chat-release-", "").replace(".apk", "");
    }

    @Override
    public ModuleType moduleType() {
        return ModuleType.AUTOUPDATE;
    }

    @Override
    public Object handle(RestMessage message) {
        if (latestVersion.equals("") || latestVersion.equals(message.getData().toString())) {
            return "newest";
        }
        return robotConfig.getDomain() + "/hospital/static/apk/" + latestFileName;
    }
}
