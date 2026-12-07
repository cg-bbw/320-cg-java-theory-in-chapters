package ch.bbw.cge._12_design_patterns.factory_method;

public class SmsNotificationCreator extends NotificationCreator {
    @Override
    protected Notification createNotification() {
        return new SmsNotification();
    }
}
