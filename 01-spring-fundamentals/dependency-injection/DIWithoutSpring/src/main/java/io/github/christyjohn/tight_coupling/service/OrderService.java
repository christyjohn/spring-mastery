package io.github.christyjohn.tight_coupling.service;

import io.github.christyjohn.tight_coupling.notification.SMSService;

public class OrderService {

    //EmailService notification = new EmailService();
    SMSService notification = new SMSService();
    //PopUpNotificationService notification = new PopUpNotificationService();

    public void placeOrder() {
        System.out.println("Order placed.");
        notification.sendNotification();
    }
}
