package io.github.christyjohn.dependency_injection.notification;

public class EmailService implements NotificationService {

    @Override
    public void sendNotification() {
        System.out.println("Email notification send.");
    }
}
