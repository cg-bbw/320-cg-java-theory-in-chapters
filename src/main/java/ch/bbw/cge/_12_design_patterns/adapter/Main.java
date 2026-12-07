package ch.bbw.cge._12_design_patterns.adapter;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Adapter Pattern Demo ---");
        Scanner scanner = new Scanner(System.in);

        String weiter = "j";

        // Die Schleife läuft, solange der Benutzer "j" (oder "J") eingibt
        while (weiter.equalsIgnoreCase("j")) {
            System.out.print("\nGib die Temperatur in Celsius ein: ");
            double inputCelsius = scanner.nextDouble();

            // 1. Sensor mit dem eingegebenen Wert erstellen
            CelsiusSensor celsiusSensor = new CelsiusSensor(inputCelsius);
            System.out.println("Sensor (Celsius): " + celsiusSensor.getTemperatureInCelsius() + " °C");

            // 2. Adapter rechnet es in Fahrenheit um
            FahrenheitTarget adapter = new TemperatureAdapter(celsiusSensor);
            System.out.println("Adapter (Fahrenheit): " + adapter.getTemperatureInFahrenheit() + " °F");

            // Fragen, ob eine weitere Umrechnung gewünscht ist
            System.out.print("\nNoch eine Temperatur umrechnen? (j/n): ");
            weiter = scanner.next();
        }

        System.out.println("Programm beendet. Tschüss!");
        scanner.close();
    }
}