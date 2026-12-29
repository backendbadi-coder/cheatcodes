package com.example.shop.payment;

import java.util.concurrent.atomic.AtomicInteger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** Pretends to be an unreliable external payment API. */
@Component
public class FlakyPaymentClient {

    private static final Logger log = LoggerFactory.getLogger(FlakyPaymentClient.class);

    private final AtomicInteger failuresLeft = new AtomicInteger();
    private final AtomicInteger attempts = new AtomicInteger();

    public void reset(int failures) {
        failuresLeft.set(failures);
        attempts.set(0);
    }

    public int attempts() {
        return attempts.get();
    }

    public String charge() {
        int attempt = attempts.incrementAndGet();
        if (failuresLeft.getAndDecrement() > 0) {
            log.warn("Attempt {} failed", attempt);
            throw new IllegalStateException("Payment API temporarily unavailable");
        }
        log.info("Attempt {} succeeded", attempt);
        return "Payment OK";
    }
}
