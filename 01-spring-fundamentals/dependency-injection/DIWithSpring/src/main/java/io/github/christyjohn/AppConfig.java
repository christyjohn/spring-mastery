package io.github.christyjohn;

import io.github.christyjohn.service.OrderService;
import io.github.christyjohn.service.payment.PaymentService;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {

    /*public OrderService createOrderService(PaymentService paymentService) {
        return new OrderService(paymentService);
    }*/
}
