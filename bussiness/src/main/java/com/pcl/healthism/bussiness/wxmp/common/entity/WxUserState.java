package com.pcl.healthism.bussiness.wxmp.common.entity;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum WxUserState {
    FOOD(1, "食物"),
    EMOTION(2, "情绪"),
    INIT(99, "初始");
    private int code;
    private String desc;

    WxUserState(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }

    public int getCode() {
        return code;
    }

    private static Map<Integer, WxUserState> enumMap;

    static {
        enumMap = Stream.of(values()).collect(Collectors.toMap(l -> l.code, l -> l));
    }

    public static WxUserState from(int code) {
        return enumMap.getOrDefault(code, INIT);
    }
}
