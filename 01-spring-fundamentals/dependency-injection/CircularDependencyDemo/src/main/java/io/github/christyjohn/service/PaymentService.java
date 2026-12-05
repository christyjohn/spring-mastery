package io.github.christyjohn.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
/*
    OrderService orderService;

    public PaymentService(OrderService orderService) {
        this.orderService = orderService;
    }*/

    public void pay() {
        System.out.println("Payment done.");

        // not it's reponnsibility
        //orderService.getOrderDetails();
    }
}
