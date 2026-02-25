package com.inframind.event;

import com.inframind.service.AnomalyService;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class AnomalyEventListener {

    private final AnomalyService anomalyService;

    public AnomalyEventListener(AnomalyService anomalyService) {
        this.anomalyService = anomalyService;
    }

    @Async
    @EventListener
    public void handleAnomalyEvent(AnomalyEvent event) {
        anomalyService.triggerAnomaly(
                event.getServerName(),
                event.getRiskScore()
        );
    }
}