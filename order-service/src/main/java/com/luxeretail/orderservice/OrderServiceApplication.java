package com.luxeretail.orderservice;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@SpringBootApplication
@RestController
@RequestMapping("/api/orders")
public class OrderServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }

    @PostMapping("/create")
    public Map<String, String> createOrder(@RequestParam String itemId, @RequestParam int quantity) {
        String orderId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return Map.of("orderId", orderId, "itemId", itemId, "status", "CREATED", "quantity", String.valueOf(quantity));
    }
}