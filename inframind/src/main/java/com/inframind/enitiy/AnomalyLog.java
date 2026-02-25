package com.inframind.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class AnomalyLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serverName;
    private double riskScore;
    private String message;
    private LocalDateTime detectedAt;

    public AnomalyLog() {}

    public AnomalyLog(String serverName, double riskScore, String message) {
        this.serverName = serverName;
        this.riskScore = riskScore;
        this.message = message;
        this.detectedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getServerName() {
        return serverName;
    }

    public void setServerName(String serverName) {
        this.serverName = serverName;
    }

    public double getRiskScore() {
        return riskScore;
    }

    public void setRiskScore(double riskScore) {
        this.riskScore = riskScore;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getDetectedAt() {
        return detectedAt;
    }

    public void setDetectedAt(LocalDateTime detectedAt) {
        this.detectedAt = detectedAt;
    }
// getters & setters
}