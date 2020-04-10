package com.pcl.healthism.bussiness.userhealth.entity;

import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum Physique {
    T0(0, "未知体质"),
    T1(1, "健康平和体质"),
    T2(2, "怕冷阳虚体质"),
    T3(3, "缺水阴虚体质"),
    T4(4, "气短气虚体质"),
    T5(5, "长痘湿热体质"),
    T6(6, "体胖痰湿体质"),
    T7(7, "长斑血瘀体质"),
    T8(8, "郁闷气郁体质"),
    T9(9, "过敏忒颤体质");

    Physique(int id, String desc) {
        this.id = id;
        this.desc = desc;
    }


    private int id;
    private String desc;

    private final static Map<Integer, Physique> enumMap;
    private final static Map<String, Physique> valEnumMap;
    private final static List<String> vals ;
    static {
         enumMap = Maps.uniqueIndex(Arrays.asList(values()), l -> l.getId());
         valEnumMap = Maps.uniqueIndex(Arrays.asList(values()), l -> l.getDesc());
         vals = Collections.unmodifiableList(Stream.of(values()).map(l -> l.getDesc()).collect(Collectors.toList()));
    }

    public int getId() {
        return id;
    }

    public String getDesc() {
        return desc;
    }

    public static List<String> toList() {
        return vals;
    }

    public static Physique from(int id) {
        Preconditions.checkArgument(enumMap.containsKey(id), id + " is not a valid physique id");
        return enumMap.get(id);
    }

    public static Physique from(String desc) {
        Preconditions.checkArgument(valEnumMap.containsKey(desc), desc + " is not a valid physique desc");
        return valEnumMap.get(desc);
    }

}
