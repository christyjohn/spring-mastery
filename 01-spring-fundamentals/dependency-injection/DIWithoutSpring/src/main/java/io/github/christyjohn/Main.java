package io.github.christyjohn;


import io.github.christyjohn.dependency_injection.notification.EmailService;
import io.github.christyjohn.dependency_injection.notification.NotificationService;
import io.github.christyjohn.dependency_injection.notification.PopUpNotificationService;
import io.github.christyjohn.dependency_injection.notification.SMSService;
import io.github.christyjohn.dependency_injection.service.OrderService;
/*
import io.github.christyjohn.loose_coupling.notification.EmailService;
import io.github.christyjohn.loose_coupling.notification.NotificationService;
*/

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       /* OrderService order = new OrderService();

        order.placeOrder();*/

        NotificationService emailService = new EmailService();
        NotificationService smsService = new SMSService();
        NotificationService popupService = new PopUpNotificationService();

        OrderService order = new OrderService(popupService);
        order.placeOrder();
    }
}