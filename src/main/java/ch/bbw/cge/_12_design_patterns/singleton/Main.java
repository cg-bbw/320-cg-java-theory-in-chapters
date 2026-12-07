package ch.bbw.cge._12_design_patterns.singleton;

public class Main {
    public static void main(String[] args) {
        Server firstServer = Server.getInstance();
        Server secondServer = Server.getInstance();

        System.out.println("Are both variables the same object? "
                + (firstServer == secondServer));

        firstServer.start();
        System.out.println("Second server also sees the running state: "
                + secondServer.isRunning());

        secondServer.stop();
        System.out.println("First server sees the stopped state: "
                + firstServer.isRunning());
    }
}
