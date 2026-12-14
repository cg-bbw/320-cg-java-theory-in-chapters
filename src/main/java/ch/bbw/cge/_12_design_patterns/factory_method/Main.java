package ch.bbw.cge._12_design_patterns.factory_method;

public class Main {
    public static void main(String[] args) {
        NotificationCreator emailCreator = new EmailNotificationCreator();
        NotificationCreator smsCreator = new SmsNotificationCreator();
        NotificationCreator whatsAppCreator = new WhatsAppNotificationCreator();
        NotificationCreator inAppCreator = new InAppNotificationCreator();

        emailCreator.notifyUser("alex@example.com", "Your order is ready.");
        smsCreator.notifyUser("+41791234567", "Your order is ready.");
        whatsAppCreator.notifyUser("+41791234567", "Your order is ready.");
        inAppCreator.notifyUser("alex", "Your order is ready.");
    }
}
