package com.pcl.healthism.bussiness.manager.security;

public class ManagerContext {
    private final static ThreadLocal<String> MANAGER = ThreadLocal.withInitial(() -> "");

    public static String getManager() {
        return MANAGER.get();
    }

    public static void setManager(String manager) {
        MANAGER.set(manager);
    }

    public static void reset() {
        MANAGER.remove();
    }


}
