package com.pcl.healthism.bussiness.userhealth.entity;

import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum InterventionPrograms {
    T0(0, "宣教手册"),
    T1(1, "药膳包"),
    T2(2, "针刺疗法"),
    T3(3, "电针疗法"),
    T4(4, "耳穴疗法"),
    T5(5, "灸法"),
    T6(6, "推拿按摩"),
    T7(7, "穴位贴敷"),
    T8(8, "足浴包"),
    T9(9, "中药调体包"),
    T10(10, "拔罐疗法"),
    T11(11, "健康评估"),
    T13(12, "穴位埋线"),
    T14(13, "刺络拔罐"),
    ;
    private int code;
    private String desc;

    private final static Map<Integer,InterventionPrograms> enumMap;
    private final static Map<String,InterventionPrograms>valEnumMap;
    private final static List<String> vals;

    static {
        enumMap = Maps.uniqueIndex(Arrays.asList(values()),l -> l.getCode());
        valEnumMap = Maps.uniqueIndex(Arrays.asList(values()), l -> l.getDesc());
        vals = Collections.unmodifiableList(Stream.of(values()).map(l -> l.getDesc()).collect(Collectors.toList()));
    }

    InterventionPrograms(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static List<String> toList() {
        return vals;
    }

    public static InterventionPrograms from(int code) {
        Preconditions.checkArgument(enumMap.containsKey(code), code + "is not InterventionPrograms code");
        return enumMap.get(code);
    }

    public static InterventionPrograms from(String desc) {
        Preconditions.checkArgument(valEnumMap.containsKey(desc), desc + "is not InterventionPrograms desc");
        return valEnumMap.get(desc);
    }

}
