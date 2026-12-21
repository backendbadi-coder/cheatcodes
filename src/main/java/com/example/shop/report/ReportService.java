package com.example.shop.report;

import java.util.concurrent.CompletableFuture;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class ReportService {

    private static final Logger log = LoggerFactory.getLogger(ReportService.class);

    /** Plain method: the caller waits 2 seconds. */
    public String build(String name) {
        log.info("Building {} on {}", name, Thread.currentThread().getName());
        sleep(2000);
        return name + " report";
    }

    // ★ CHEAT CODE #15: runs on another thread, caller gets a future at once
    @Async
    public CompletableFuture<String> buildAsync(String name) {
        return CompletableFuture.completedFuture(build(name));
    }

    @Async
    public void sendEmail(String to) {
        sleep(2000);
        log.info("Email sent to {} on {}", to, Thread.currentThread().getName());
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
