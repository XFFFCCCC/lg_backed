package com.pcl.healthism.bussiness.manager.security;

import com.google.common.collect.Maps;

import java.util.Arrays;
import java.util.Map;

public enum Manager {
    DEVELOP("manager", "m#$123456"),
    DOCTOR("doctor", "lg#123456"),
    NONE("none", "nothing")
    ;
    private String name;
    private String secret;

    Manager(String name, String secret) {
        this.name = name;
        this.secret = secret;
    }

    public String getName() {
        return name;
    }

    public String getSecret() {
        return secret;
    }

    private final static Map<String, Manager> enumMap;

    static {
        enumMap = Maps.uniqueIndex(Arrays.asList(values()), l -> l.getName());
    }

    public static Manager from(String name) {
        if (name == null) {
            return NONE;
        }
        return enumMap.getOrDefault(name, NONE);
    }

}
