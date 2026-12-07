package ch.bbw.cge._12_design_patterns.singleton;

public class Server {
    private static final Server INSTANCE = new Server();

    private boolean running;

    private Server() {
    }

    public static Server getInstance() {
        return INSTANCE;
    }

    public void start() {
        running = true;
        System.out.println("Server started");
    }

    public void stop() {
        running = false;
        System.out.println("Server stopped");
    }

    public boolean isRunning() {
        return running;
    }
}
