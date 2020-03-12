package com.pcl.healthism.bussiness.wxmp.menu;

import com.google.common.collect.Maps;

import java.util.Arrays;
import java.util.Map;

public enum MenuKey {

    RECORD_EMOTION("HEALTH_EMOTION_001"),

    RECORD_FOOD("HEALTH_FOOD_001"),

    RECORD_EVENT("HEALTH_EVENT_001"),

    REPORT_HEALTH("HEALTH_REPORT_001"),

    RECORD_DAILY("HEALTH_RECORD_001"),
    RECORD_WEEKLY("HEALTH_RECORD_002"),

    UNKNOWN("HEALTH_UNKNOWN");
    private String code;

    MenuKey(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    private final static Map<String, MenuKey> enumMap;

    static {
        enumMap = Maps.uniqueIndex(Arrays.asList(values()), l -> l.getCode());
    }

    public static MenuKey from(String code) {
        return enumMap.getOrDefault(code, UNKNOWN);
    }

}
