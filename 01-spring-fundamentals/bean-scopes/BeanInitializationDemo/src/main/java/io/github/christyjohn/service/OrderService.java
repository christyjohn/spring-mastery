package io.github.christyjohn.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
//@Lazy
public class OrderService {

    PaymentService paymentService;

    public OrderService(@Lazy PaymentService paymentService) {
        this.paymentService = paymentService;

        System.out.println("Order service created");
    }

    public void placeOrder() {
        paymentService.pay();
        System.out.println("Order placed");
    }
}
