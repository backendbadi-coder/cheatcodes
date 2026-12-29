package com.example.shop.payment;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

    private final PaymentService service;
    private final FlakyPaymentClient client;

    public PaymentController(PaymentService service, FlakyPaymentClient client) {
        this.service = service;
        this.client = client;
    }

    @GetMapping("/pay")
    public String pay(@RequestParam(defaultValue = "2") int failures) {
        client.reset(failures);
        String result = service.payWithRetry();
        return result + " after " + client.attempts() + " attempts";
    }

    @GetMapping("/pay-no-retry")
    public String payNoRetry(@RequestParam(defaultValue = "2") int failures) {
        client.reset(failures);
        return service.payWithoutRetry();
    }
}
