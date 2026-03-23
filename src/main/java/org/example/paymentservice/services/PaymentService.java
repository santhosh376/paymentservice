package org.example.paymentservice.services;

import org.example.paymentservice.adapters.paymentgatewayadapters.PaymentGatewayAdapter;
import org.example.paymentservice.adapters.paymentgatewayadapters.PaymentGatewayStrategy;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class PaymentService {

    private final PaymentGatewayStrategy paymentGatewayStrategy;

    public PaymentService(PaymentGatewayStrategy paymentGatewayStrategy){
        this.paymentGatewayStrategy = paymentGatewayStrategy;
    }

    public String createPaymentLink(Long id){
        // 1.Get the order details from order service
        // restTemplate.getForObject("http://orderService.snathosh.dev/orders/{orderId}", order.class, orderId)
        // price = order.getPrice();
        // hardcoded
        Long price = 15L;

        // 2. get a payment gateway based upon strategy
        PaymentGatewayAdapter paymentGatewayAdapter = paymentGatewayStrategy.getPaymentGateway();

        // 3. call the payment gateway to create payment link
        try{
            return paymentGatewayAdapter.createPaymentLink(price);
        }catch(Exception e){
            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Unable to create payment link from gateway",
                    e
            );
        }
    }
}
