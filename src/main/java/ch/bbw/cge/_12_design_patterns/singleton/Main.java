package ch.bbw.cge._12_design_patterns.singleton;

public class Main {
    public static void main(String[] args) {
        Server firstReference = Server.getInstance();
        Server secondReference = Server.getInstance();

        System.out.println("Same instance: " + (firstReference == secondReference));

        firstReference.start();
        System.out.println("Second reference sees: running = "
                + secondReference.isRunning());

        secondReference.stop();
        System.out.println("First reference sees: running = "
                + firstReference.isRunning());
    }
}
