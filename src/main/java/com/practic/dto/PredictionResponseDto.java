package com.practic.dto;

public class PredictionResponseDto {

    private double predictedValue;

    public PredictionResponseDto() {}

    public PredictionResponseDto(double predictedValue) {
        this.predictedValue = predictedValue;
    }

    public double getPredictedValue() {
        return predictedValue;
    }

    public void setPredictedValue(double predictedValue) {
        this.predictedValue = predictedValue;
    }
}



