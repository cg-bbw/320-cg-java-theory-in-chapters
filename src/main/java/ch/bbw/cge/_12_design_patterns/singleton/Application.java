package ch.bbw.cge._12_design_patterns.singleton;

public class Application {

    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("Programm gestartet");
        logger2.log("Benutzer angemeldet");

        System.out.println("Gleiche Instanz: " + (logger1 == logger2));
    }
}
