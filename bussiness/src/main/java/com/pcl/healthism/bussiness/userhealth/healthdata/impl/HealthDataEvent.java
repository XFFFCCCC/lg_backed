package com.pcl.healthism.bussiness.userhealth.healthdata.impl;

import com.pcl.healthism.bussiness.userhealth.healthdata.dto.Member;
import lombok.Data;
import org.springframework.context.ApplicationEvent;

@Data
public class HealthDataEvent extends ApplicationEvent {
    private String key;
    private Member member;
    private Object data;

    public HealthDataEvent(Object source, Member member, String key, Object data) {
        super(source);
        this.key = key;
        this.data = data;
        this.member = member;
    }
}
