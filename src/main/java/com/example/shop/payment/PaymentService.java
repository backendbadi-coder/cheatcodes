package com.example.shop.payment;

import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final FlakyPaymentClient client;

    public PaymentService(FlakyPaymentClient client) {
        this.client = client;
    }

    // ★ CHEAT CODE #16: 1 try + up to 3 retries, waiting 500 ms, then 1000 ms, then 2000 ms
    @Retryable(includes = IllegalStateException.class, maxRetries = 3, delay = 500, multiplier = 2)
    public String payWithRetry() {
        return client.charge();
    }

    public String payWithoutRetry() {
        return client.charge();
    }
}
