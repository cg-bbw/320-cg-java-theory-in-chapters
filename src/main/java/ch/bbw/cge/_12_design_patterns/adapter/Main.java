package ch.bbw.cge._12_design_patterns.adapter;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Adapter Pattern Demo ---");

        CelsiusSensor celsiusSensor = new CelsiusSensor();
        System.out.println("Sensor (Celsius): " + celsiusSensor.getTemperatureInCelsius() + " °C");

        FahrenheitTarget adapter = new TemperatureAdapter(celsiusSensor);
        System.out.println("Adapter (Fahrenheit): " + adapter.getTemperatureInFahrenheit() + " °F");
    }
}
