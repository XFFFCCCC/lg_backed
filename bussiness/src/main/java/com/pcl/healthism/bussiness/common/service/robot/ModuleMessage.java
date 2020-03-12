package com.pcl.healthism.bussiness.common.service.robot;

/**
 * 模块消息，对于模块部分看到的消息内容
 */
public class ModuleMessage {
    private int module;
    private int func;
    private Object data;

    public ModuleMessage() {}

    public ModuleMessage(int module, int func, Object data) {
        this.module = module;
        this.func = func;
        this.data = data;
    }

    public int getModule() {
        return module;
    }

    public void setModule(int module) {
        this.module = module;
    }

    public int getFunc() {
        return func;
    }

    public void setFunc(int func) {
        this.func = func;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "ModuleMessage{" +
                "module=" + module +
                ", func=" + func +
                ", data=" + data +
                '}';
    }
}
