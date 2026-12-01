package io.github.christyjohn.loose_coupling.service;

import io.github.christyjohn.loose_coupling.notification.EmailService;
import io.github.christyjohn.loose_coupling.notification.NotificationService;
import io.github.christyjohn.loose_coupling.notification.PopUpNotificationService;
import io.github.christyjohn.loose_coupling.notification.SMSService;

public class OrderService {

    //NotificationService notification = new EmailService();
    //NotificationService notification = new SMSService();
    NotificationService notification = new PopUpNotificationService();

    public void placeOrder() {
        System.out.println("Order placed.");
        notification.sendNotification();
    }
}
