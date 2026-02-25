package com.inframind.event;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class AnomalyEventPublisher {

    private final ApplicationEventPublisher publisher;

    public AnomalyEventPublisher(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void publish(String serverName, double riskScore) {
        publisher.publishEvent(new AnomalyEvent(serverName, riskScore));
    }
}