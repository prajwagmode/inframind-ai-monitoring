package com.inframind.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AiPredictionRequest {

    @JsonProperty("cpu")
    private double cpu;

    @JsonProperty("memory")
    private double memory;

    @JsonProperty("disk")
    private double disk;

    public AiPredictionRequest(double cpu, double memory, double disk) {
        this.cpu = cpu;
        this.memory = memory;
        this.disk = disk;
    }

    public double getCpu() { return cpu; }
    public double getMemory() { return memory; }
    public double getDisk() { return disk; }
}