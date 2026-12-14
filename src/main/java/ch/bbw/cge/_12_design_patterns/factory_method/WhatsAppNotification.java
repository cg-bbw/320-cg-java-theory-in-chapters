package ch.bbw.cge._12_design_patterns.factory_method;

public class WhatsAppNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("WhatsApp to " + recipient + ": " + message);
    }
}
