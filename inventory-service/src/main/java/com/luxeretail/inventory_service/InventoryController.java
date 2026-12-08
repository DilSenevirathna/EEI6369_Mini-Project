package com.luxeretail.inventory_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/inventory") // Good practice to use versioning in APIs
public class InventoryController {

    private final InventoryService inventoryService;

    @Autowired
    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // GET: Check stock (High-speed endpoint for shoppers)
    @GetMapping("/{itemId}")
    public ResponseEntity<InventoryResponse> checkStock(@PathVariable String itemId) {
        InventoryResponse response = inventoryService.checkStock(itemId);
        return ResponseEntity.ok(response);
    }

    // POST: Reserve stock (Triggered when they click "Checkout")
    @PostMapping("/{itemId}/reserve")
    public ResponseEntity<InventoryResponse> reserveStock(
            @PathVariable String itemId, 
            @RequestParam int quantity) {
        
        InventoryResponse response = inventoryService.reserveStock(itemId, quantity);
        if ("SUCCESS".equals(response.getStatus())) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
}