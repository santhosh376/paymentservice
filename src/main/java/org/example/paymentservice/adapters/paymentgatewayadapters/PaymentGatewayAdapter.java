package org.example.paymentservice.adapters.paymentgatewayadapters;

import java.io.IOException;

public interface PaymentGatewayAdapter {

    public String createPaymentLink(Long price) throws IOException;
}
