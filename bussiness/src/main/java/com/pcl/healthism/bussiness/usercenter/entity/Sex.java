package com.pcl.healthism.bussiness.usercenter.entity;

import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;

import java.util.Arrays;
import java.util.Map;

public enum Sex {
    BOY(1, "男"),
    GIRL(2, "女")
    ;
    private int code;
    private String desc;
    private final static Map<String, Sex> valEnumMap;
    private final static Map<Integer, Sex> enumMap;

    static {
        valEnumMap = Maps.uniqueIndex(Arrays.asList(values()), l -> l.getDesc());
        enumMap = Maps.uniqueIndex(Arrays.asList(values()), l -> l.getCode());
    }

    Sex(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static Sex from(int id) {
        Preconditions.checkArgument(enumMap.containsKey(id), id + " is not a valid sex id");
        return enumMap.get(id);
    }

    public static Sex from(String desc) {
        Preconditions.checkArgument(valEnumMap.containsKey(desc), desc + " is not a valid sex desc");
        return valEnumMap.get(desc);
    }
}
