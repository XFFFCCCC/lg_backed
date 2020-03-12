package com.pcl.healthism.bussiness.wxmp.menu;

public enum UserMenuTag {
    UNBIND("UNBIND"),
    BIND("BIND")
    ;
    private String tag;

    UserMenuTag(String tag) {
        this.tag = tag;
    }

    public String getTag() {
        return tag;
    }
}
