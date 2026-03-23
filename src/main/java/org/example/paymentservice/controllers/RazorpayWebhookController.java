package org.example.paymentservice.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RazorpayWebhookController {

    @PostMapping("/payments/webhook")
    public ResponseEntity<String> handleWebhook(@RequestBody String payload) {

        System.out.println("Webhook received: " + payload);

        // TODO: verify signature (important in real apps)

        return ResponseEntity.ok("OK");
    }
}
