package com.example.shop.jobs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ShopJobs {

    private static final Logger log = LoggerFactory.getLogger(ShopJobs.class);

    // Every 5 seconds, counted from the start of the previous run
    @Scheduled(fixedRate = 5000)
    public void heartbeat() {
        log.info("heartbeat");
    }

    // Waits 5 seconds after the previous run ENDS (so ~8 s between starts)
    @Scheduled(fixedDelay = 5000, initialDelay = 2000)
    public void slowReport() throws InterruptedException {
        log.info("slow report started");
        Thread.sleep(3000);
        log.info("slow report finished");
    }

    // ★ CHEAT CODE #13: cron from application.yml (6 fields: sec min hour day month weekday)
    @Scheduled(cron = "${jobs.cleanup.cron}")
    public void cleanup() {
        log.info("cleanup job ran");
    }
}
