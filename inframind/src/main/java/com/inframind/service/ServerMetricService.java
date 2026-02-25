package com.inframind.service;

import com.inframind.ai.client.AiClient;
import com.inframind.dto.AiPredictionRequest;
import com.inframind.dto.PredictionResponse;
import com.inframind.entity.AnomalyLog;
import com.inframind.entity.ServerMetric;
import com.inframind.event.AnomalyEventPublisher;
import com.inframind.repository.AnomalyLogRepository;
import com.inframind.repository.ServerMetricRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.beans.factory.annotation.Value;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class ServerMetricService {

    private final ServerMetricRepository repository;
    private final AnomalyEventPublisher eventPublisher;
    private final AiClient aiClient;
    private final AnomalyLogRepository anomalyLogRepository;

    @Value("${anomaly.cooldown-minutes}")
    private long cooldownMinutes;

    public ServerMetricService(ServerMetricRepository repository,
                               AnomalyEventPublisher eventPublisher,
                               AiClient aiClient,
                               AnomalyLogRepository anomalyLogRepository) {

        this.repository = repository;
        this.eventPublisher = eventPublisher;
        this.aiClient = aiClient;
        this.anomalyLogRepository = anomalyLogRepository;
    }

    public ServerMetric saveMetric(ServerMetric metric) {

        metric.setTimestamp(LocalDateTime.now());
        ServerMetric savedMetric = repository.save(metric);

        try {

            AiPredictionRequest request =
                    new AiPredictionRequest(
                            metric.getCpuUsage(),
                            metric.getMemoryUsage(),
                            metric.getDiskUsage()
                    );

            PredictionResponse prediction =
                    aiClient.predict(request);

            if (prediction != null && prediction.isAnomalyDetected()) {

                boolean shouldPublish = true;

                Optional<AnomalyLog> lastAnomaly =
                        anomalyLogRepository
                                .findTopByServerNameOrderByDetectedAtDesc(
                                        metric.getServerName()
                                );

                if (lastAnomaly.isPresent()) {

                    LocalDateTime lastTime =
                            lastAnomaly.get().getDetectedAt();

                    long minutesSinceLast =
                            Duration.between(lastTime, LocalDateTime.now())
                                    .toMinutes();

                    if (minutesSinceLast < cooldownMinutes) {
                        shouldPublish = false;
                        System.out.println("Cooldown active. Skipping anomaly log.");
                    }
                }

                if (shouldPublish) {
                    eventPublisher.publish(
                            metric.getServerName(),
                            prediction.getCompositeRiskScore()
                    );
                }
            }

        } catch (Exception ex) {
            System.out.println("⚠ AI service unavailable: " + ex.getMessage());
        }

        return savedMetric;
    }

    public List<ServerMetric> getAllMetrics() {
        return repository.findAll();
    }

    public List<ServerMetric> getMetricsByServer(String serverName) {
        return repository.findByServerName(serverName);
    }

    public Page<ServerMetric> getMetricsPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findAll(pageable);
    }
}