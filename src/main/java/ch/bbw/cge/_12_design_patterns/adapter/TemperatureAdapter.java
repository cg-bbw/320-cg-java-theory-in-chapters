package ch.bbw.cge._12_design_patterns.adapter;

public class TemperatureAdapter implements FahrenheitTarget {
    private CelsiusSensor celsiusSensor;

    public TemperatureAdapter(CelsiusSensor celsiusSensor) {
        this.celsiusSensor = celsiusSensor;
    }

    @Override
    public double getTemperatureInFahrenheit() {
        double celsius = celsiusSensor.getTemperatureInCelsius();
        return (celsius * 1.8) + 32;
    }
}
