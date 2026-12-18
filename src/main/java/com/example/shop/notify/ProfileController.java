package com.example.shop.notify;

import java.util.Arrays;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProfileController {

    private final Environment env;
    private final NotificationSender sender;
    private final String greeting;

    public ProfileController(Environment env, NotificationSender sender, @Value("${app.greeting}") String greeting) {
        this.env = env;
        this.sender = sender;
        this.greeting = greeting;
    }

    @GetMapping("/profile")
    public Map<String, String> profile() {
        return Map.of("activeProfiles", Arrays.toString(env.getActiveProfiles()), "greeting", greeting);
    }

    @PostMapping("/notify")
    public String notifyUser() {
        return sender.send("Order shipped!");
    }
}
