package com.example.shop.notify;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class EmailNotificationSender implements NotificationSender {

    @Override
    public String send(String message) {
        // A real app would send an email here
        return "EMAIL (pretend): " + message;
    }
}
