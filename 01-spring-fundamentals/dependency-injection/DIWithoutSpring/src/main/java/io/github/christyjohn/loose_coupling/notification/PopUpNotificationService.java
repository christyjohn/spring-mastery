package io.github.christyjohn.loose_coupling.notification;

public class PopUpNotificationService implements NotificationService {

    @Override
    public void sendNotification() {
        System.out.println("Popup notification send.");
    }
}
