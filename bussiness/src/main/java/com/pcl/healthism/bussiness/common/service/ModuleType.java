package com.pcl.healthism.bussiness.common.service;

import java.util.HashMap;
import java.util.Map;

public enum ModuleType {
    FOOD(1),
    EVENT(2),
    EMOTION(3),
    KNOWLEDGE(4),
    DEVICE(5),
    USERHEALTH(6),
    MANAGER(7),
    AUTOUPDATE(8),
    UNKNOWN(99); //未知的模块

    private int code;
    private static Map<Integer, ModuleType> typeMap;
    static {
        typeMap = new HashMap<>();
        for (ModuleType item : values()) {
            typeMap.put(item.code, item);
        }
    }

    ModuleType(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static ModuleType from(int code) {
        return typeMap.getOrDefault(code, ModuleType.UNKNOWN);
    }

}
