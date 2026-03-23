package org.example.paymentservice.adapters.paymentgatewayadapters.razorpay;

import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.razorpay.RazorpayClient;

@Configuration
public class RazorpayConfiguration {

    @Value("${razorpay.key}")
    private String key;
    @Value("${razorpay.secret}")
    private String secret;

    @Bean
    public RazorpayClient getRazorpayClient() throws RazorpayException {
         return new RazorpayClient(key, secret);
    }
}
