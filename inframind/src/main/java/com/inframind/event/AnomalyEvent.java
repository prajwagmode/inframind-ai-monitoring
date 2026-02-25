package com.inframind.event;

public class AnomalyEvent {

    private final String serverName;
    private final double riskScore;

    public AnomalyEvent(String serverName, double riskScore) {
        this.serverName = serverName;
        this.riskScore = riskScore;
    }

    public String getServerName() {
        return serverName;
    }

    public double getRiskScore() {
        return riskScore;
    }
}