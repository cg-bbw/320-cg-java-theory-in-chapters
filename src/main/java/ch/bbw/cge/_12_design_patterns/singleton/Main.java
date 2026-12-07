package ch.bbw.cge._12_design_patterns.singleton;

public class Main {
    public static void main(String[] args) {
        Server serverFromClientOne = Server.getInstance();
        Server serverFromClientTwo = Server.getInstance();

        System.out.println("Same object: " + (serverFromClientOne == serverFromClientTwo));

        serverFromClientOne.start();
        serverFromClientOne.handleRequest();
        serverFromClientTwo.handleRequest();

        System.out.println("Running: " + serverFromClientTwo.isRunning());
        System.out.println("Shared request count: " + serverFromClientTwo.getRequestCount());

        serverFromClientTwo.stop();
        System.out.println("Stopped: " + !serverFromClientOne.isRunning());
    }
}
