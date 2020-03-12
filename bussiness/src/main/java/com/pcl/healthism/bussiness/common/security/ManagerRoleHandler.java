package com.pcl.healthism.bussiness.common.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@Slf4j
public class ManagerRoleHandler implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (request.getMethod().toUpperCase().equals(HttpMethod.OPTIONS.name())) {
            //添加跨域支持的头部
            response.setHeader("Access-Control-Allow-Headers", "Mmp");
            return true; //要十分注意这里返回true，允许spring框架做后续的跨域处理
        }

        String managerId = request.getHeader("Mmp");
        //String managerId = "doctor";
        if (managerId == null || managerId.equals("")) {
            response.sendError(400, "permission not allowed");
            return false;
        }
        if ( Manager.from(managerId) != Manager.NONE) {
            ManagerContext.setManager(managerId);
            return true;
        }
        response.sendError(400, "permission not allowed");
        return false;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        ManagerContext.reset();
    }

}
