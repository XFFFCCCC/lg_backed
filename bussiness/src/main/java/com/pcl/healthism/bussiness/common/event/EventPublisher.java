package com.pcl.healthism.bussiness.common.event;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class EventPublisher {
    private static ApplicationEventPublisher publisher;

    public EventPublisher(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    public static  <T> void publish(T event) {
        publisher.publishEvent(event);
    }
}
