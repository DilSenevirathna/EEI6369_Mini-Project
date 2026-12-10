
package com.luxeretail.orderservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
import java.util.List;
import java.util.UUID;

@SpringBootApplication
@RestController
@RequestMapping("/api/orders")
public class OrderServiceApplication {

    private final OrderRepository orderRepository;

    public OrderServiceApplication(
            OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(
            OrderServiceApplication.class, args);
    }

    @PostMapping("/create")
    public Map<String, String> createOrder(
            @RequestParam String itemId,
            @RequestParam int quantity) {

        if (quantity <= 0 || itemId.isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid item ID or quantity"
            );
        }

        String orderId = UUID.randomUUID().toString();

        OrderEntity order = new OrderEntity(
            orderId,
            itemId,
            quantity,
            "CREATED"
        );

        orderRepository.save(order);

        return Map.of(
            "orderId", orderId,
            "itemId", itemId,
            "status", "CREATED",
            "quantity", String.valueOf(quantity)
        );
    }

    @GetMapping
    public List<OrderEntity> getAllOrders() {
        return orderRepository.findAll();
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderEntity> getOrder(
            @PathVariable String orderId) {

        return orderRepository.findById(orderId)
                .map(ResponseEntity::ok)
                .orElseGet(() ->
                    ResponseEntity.notFound().build());
    }
}
