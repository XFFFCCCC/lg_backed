package com.pcl.healthism.bussiness.common.security;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;

@Component
public class SecurityInterceptorConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        /**
         * 这里的addPathPatterns("/**")为配置需要拦截的方法“/**”代表所有，
         * 而后excludePathPatterns("/user/toLogin")等方法为排除哪些方法不进行拦截
         */
        registry.addInterceptor(new ManagerRoleHandler())
                .addPathPatterns("/hospital/chat/**")
                .excludePathPatterns("/hospital/chat/user/foodlogs")
                .excludePathPatterns("/hospital/chat/user/file")
                .excludePathPatterns("/hospital/chat/user/healthlogs")
                .excludePathPatterns("/hospital/chat/user/login");

    }
}
