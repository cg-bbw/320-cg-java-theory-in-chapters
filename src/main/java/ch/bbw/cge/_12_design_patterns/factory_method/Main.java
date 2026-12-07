package ch.bbw.cge._12_design_patterns.factory_method;

public class Main {
    public static void main(String[] args) {
        NotificationCreator emailCreator = new EmailNotificationCreator();
        NotificationCreator smsCreator = new SmsNotificationCreator();

        emailCreator.notifyUser("alex@example.com", "Your order is ready.");
        smsCreator.notifyUser("+41791234567", "Your order is ready.");
    }
}
