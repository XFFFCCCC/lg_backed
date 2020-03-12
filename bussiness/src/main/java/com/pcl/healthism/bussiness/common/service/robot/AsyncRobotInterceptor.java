package com.pcl.healthism.bussiness.common.service.robot;

/**
 * 实现该接口的方法会被异步调用，用于自定义拦截获取app的请求，
 */
public interface AsyncRobotInterceptor {

    void invoke(AppRequest request);

}
