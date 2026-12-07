package ch.bbw.cge._12_design_patterns.factory_method;

public abstract class NotificationCreator {
    public void notifyUser(String recipient, String message) {
        String formattedMessage = "[Notification] " + message;
        Notification notification = createNotification();
        notification.send(recipient, formattedMessage);
    }

    protected abstract Notification createNotification();
}
