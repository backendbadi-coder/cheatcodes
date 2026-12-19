package com.example.shop.order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    @GetMapping("/orders/{id}")
    public String order(@PathVariable String id) {
        // MDC values become JSON fields in structured logs
        try (MDC.MDCCloseable ignored = MDC.putCloseable("orderId", id)) {
            log.info("Order viewed");
            return "Order " + id;
        }
    }
}
