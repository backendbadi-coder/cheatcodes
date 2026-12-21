package com.example.shop.report;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService service;

    public ReportController(ReportService service) {
        this.service = service;
    }

    @GetMapping("/sync")
    public String sync() {
        long start = System.currentTimeMillis();
        List<String> reports = List.of(service.build("sales"), service.build("stock"), service.build("users"));
        return reports + " took " + (System.currentTimeMillis() - start) + " ms";
    }

    @GetMapping("/async")
    public String async() {
        long start = System.currentTimeMillis();
        CompletableFuture<String> a = service.buildAsync("sales");
        CompletableFuture<String> b = service.buildAsync("stock");
        CompletableFuture<String> c = service.buildAsync("users");
        CompletableFuture.allOf(a, b, c).join();
        List<String> reports = List.of(a.join(), b.join(), c.join());
        return reports + " took " + (System.currentTimeMillis() - start) + " ms";
    }

    @PostMapping("/email")
    public String email() {
        service.sendEmail("ravi@example.com");
        return "Request accepted, email will be sent in the background";
    }
}
