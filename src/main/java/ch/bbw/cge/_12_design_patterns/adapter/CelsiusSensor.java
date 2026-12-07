package ch.bbw.cge._12_design_patterns.adapter;

public class CelsiusSensor {
    private double temperatureInCelsius;

    public CelsiusSensor(double temperatureInCelsius) {
        this.temperatureInCelsius = temperatureInCelsius;
    }

    public double getTemperatureInCelsius() {
        return temperatureInCelsius;
    }
}