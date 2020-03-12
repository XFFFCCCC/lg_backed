package com.pcl.healthism.bussiness.common.event;

import org.springframework.context.ApplicationEvent;

public class UserReportEvent extends ApplicationEvent {
    public UserReportEvent(Object source) {
        super(source);
    }
}
