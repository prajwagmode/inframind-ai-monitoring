package com.inframind.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PredictionResponse {

    @JsonProperty("anomalyScore")
    private double compositeRiskScore;

    @JsonProperty("isAnomaly")
    private boolean anomalyDetected;

    public PredictionResponse() {
    }

    public double getCompositeRiskScore() {
        return compositeRiskScore;
    }

    public boolean isAnomalyDetected() {
        return anomalyDetected;
    }
}