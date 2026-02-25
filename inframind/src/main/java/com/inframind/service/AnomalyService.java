package com.inframind.service;

import com.inframind.entity.AnomalyLog;
import com.inframind.repository.AnomalyLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AnomalyService {

    private static final Logger log =
            LoggerFactory.getLogger(AnomalyService.class);

    private final AnomalyLogRepository repository;

    public AnomalyService(AnomalyLogRepository repository) {
        this.repository = repository;
    }

    public void triggerAnomaly(String serverName, double riskScore) {

        String message = "High risk detected for " + serverName;

        AnomalyLog anomalyLog =
                new AnomalyLog(serverName, riskScore, message);

        repository.save(anomalyLog);

        log.warn("ANOMALY TRIGGERED | server={} | riskScore={}",
                serverName, riskScore);
    }
}