package org.example.paymentservice.adapters.paymentgatewayadapters.stripe;

import org.example.paymentservice.adapters.paymentgatewayadapters.PaymentGatewayAdapter;

public class StripePaymentGatewayAdapter implements PaymentGatewayAdapter {
    @Override
    public String createPaymentLink(Long price) {
        return "";
    }
}
