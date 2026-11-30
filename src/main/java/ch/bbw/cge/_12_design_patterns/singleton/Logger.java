package ch.bbw.cge._12_design_patterns.singleton;

public class Logger {

    private static Logger instance = new Logger();

    private Logger() {
    }

    public static Logger getInstance() {
        return instance;
    }
}
