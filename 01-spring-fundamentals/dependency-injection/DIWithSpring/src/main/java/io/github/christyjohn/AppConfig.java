package io.github.christyjohn;

import io.github.christyjohn.service.OrderService;
import io.github.christyjohn.service.payment.PaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {

    @Bean
    public User createUser() {
        return new User("Christy John", 43);
    }

    @Bean
    public CartService createCartService() {
        return new CartService();
    }
}
