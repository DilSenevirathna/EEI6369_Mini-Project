package com.luxeretail.paymentservice;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@SpringBootApplication
@RestController
@RequestMapping("/api/payments")
public class PaymentServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(PaymentServiceApplication.class, args);
    }

    @PostMapping("/process")
    public Map<String, String> processPayment(@RequestParam String orderId, @RequestParam double amount) {
        // Simulate 2 seconds of processing time
        return Map.of("orderId", orderId, "status", "APPROVED", "amount", "$" + amount);
    }
}