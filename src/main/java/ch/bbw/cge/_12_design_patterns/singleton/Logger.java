package ch.bbw.cge._12_design_patterns.singleton;

public class Logger {

    private static final Logger instance = new Logger();
    private int messageCount;

    private Logger() {
    }

    public static Logger getInstance() {
        return instance;
    }

    public void log(String message) {
        messageCount++;
        System.out.println("LOG " + messageCount + ": " + message);
    }
}
