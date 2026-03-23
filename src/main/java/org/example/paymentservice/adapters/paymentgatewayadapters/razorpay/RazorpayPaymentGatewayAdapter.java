package org.example.paymentservice.adapters.paymentgatewayadapters.razorpay;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.razorpay.RazorpayClient;
import org.example.paymentservice.adapters.paymentgatewayadapters.PaymentGatewayAdapter;
import org.springframework.stereotype.Service;
import org.json.JSONObject;

@Service
public class RazorpayPaymentGatewayAdapter implements PaymentGatewayAdapter {

    private final RazorpayClient razorpayClient;

    public RazorpayPaymentGatewayAdapter(RazorpayClient razorpayClient) {
        this.razorpayClient = razorpayClient;
    }

    @Override
    public String createPaymentLink(Long price) {
        try {
            long amountInPaise = price * 100;
            JSONObject request = new JSONObject();
            
            request.put("amount", amountInPaise);
            request.put("currency", "INR");
            request.put("description", "Payment for order " + System.currentTimeMillis());
            request.put("callback_url", "https://overbearingly-unodored-jessi.ngrok-free.dev/payments/redirect");
            request.put("callback_method", "get");

            PaymentLink paymentLink = razorpayClient.paymentLink.create(request);
            String shortUrl = paymentLink.get("short_url");
            if (shortUrl.isBlank()) {
                throw new RuntimeException("short_url not found in Razorpay response");
            }
            return shortUrl;
        } catch (RazorpayException e) {
            throw new RuntimeException("Failed to create Razorpay payment link", e);
        }
    }
}
