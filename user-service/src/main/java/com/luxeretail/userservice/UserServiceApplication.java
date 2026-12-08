package com.luxeretail.userservice;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@SpringBootApplication
@RestController
@RequestMapping("/api/users")
public class UserServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }

    @GetMapping("/profile/{userId}")
    public Map<String, String> getUserProfile(@PathVariable String userId) {
        return Map.of("userId", userId, "name", "John Doe", "tier", "VIP");
    }
}