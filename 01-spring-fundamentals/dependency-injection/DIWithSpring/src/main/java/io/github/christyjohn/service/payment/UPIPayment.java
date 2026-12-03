package io.github.christyjohn.service.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
@Qualifier("upi")
public class UPIPayment implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Pay with UPI");
    }
}
