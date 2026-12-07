package ch.bbw.cge._12_design_patterns.factory_method;

public class EmailNotificationCreator extends NotificationCreator {
    @Override
    protected Notification createNotification() {
        return new EmailNotification();
    }
}
