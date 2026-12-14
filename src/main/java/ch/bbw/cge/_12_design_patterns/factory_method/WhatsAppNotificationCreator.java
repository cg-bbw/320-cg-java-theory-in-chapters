package ch.bbw.cge._12_design_patterns.factory_method;

public class WhatsAppNotificationCreator extends NotificationCreator {
    @Override
    protected Notification createNotification() {
        return new WhatsAppNotification();
    }
}
