package io.github.christyjohn.dependency_injection.notification;

public class PopUpNotificationService implements NotificationService {

    @Override
    public void sendNotification() {
        System.out.println("Popup notification send.");
    }
}
