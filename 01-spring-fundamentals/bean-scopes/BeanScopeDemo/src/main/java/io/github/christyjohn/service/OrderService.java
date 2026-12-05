package io.github.christyjohn.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope("singleton") // eager initialization
@Scope("prototype") // lazy initialization
public class OrderService {

    public OrderService() {
        System.out.println("Order service created");
    }

    public void placeOrder() {
        System.out.println("Order placed");
    }
}
