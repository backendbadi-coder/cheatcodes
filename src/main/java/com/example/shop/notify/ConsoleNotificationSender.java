package com.example.shop.notify;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class ConsoleNotificationSender implements NotificationSender {

    @Override
    public String send(String message) {
        return "CONSOLE: " + message;
    }
}
