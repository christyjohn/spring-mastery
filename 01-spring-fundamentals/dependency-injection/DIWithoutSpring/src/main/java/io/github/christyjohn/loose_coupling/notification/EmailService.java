package io.github.christyjohn.loose_coupling.notification;

public class EmailService implements NotificationService {

    @Override
    public void sendNotification() {
        System.out.println("Email notification send.");
    }
}
