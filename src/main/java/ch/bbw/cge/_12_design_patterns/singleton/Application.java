package ch.bbw.cge._12_design_patterns.singleton;

public class Application {

    public static void main(String[] args) {
        Logger firstLogger = Logger.getInstance();
        Logger secondLogger = Logger.getInstance();

        firstLogger.log("Programm gestartet");

        System.out.println("Sind beide Logger gleich? "
                + (firstLogger == secondLogger));
    }
}
