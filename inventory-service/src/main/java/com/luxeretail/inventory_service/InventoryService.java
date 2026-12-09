
package com.luxeretail.inventory_service;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class InventoryService {

    private final Map<String, InventoryItem> inventoryDb = new ConcurrentHashMap<>();

    public InventoryService() {
        inventoryDb.put("IPHONE15", new InventoryItem("IPHONE15", "iPhone 15 Pro Max", 50, true, 1199.99));
        inventoryDb.put("PS5", new InventoryItem("PS5", "PlayStation 5", 0, true, 499.99));
        inventoryDb.put("MACBOOK", new InventoryItem("MACBOOK", "MacBook Air M3", 12, true, 999.00));
    }

    public InventoryResponse checkStock(String itemId) {
        InventoryItem item = inventoryDb.get(itemId.toUpperCase());

        if (item == null) {
            return new InventoryResponse("ERROR", "Item not found in catalog.", null);
        }

        if (item.getStockQuantity() > 0) {
            return new InventoryResponse("SUCCESS", "Item is available for immediate purchase.", item);
        } else {
            return new InventoryResponse("OUT_OF_STOCK", "This flash sale item is sold out.", item);
        }
    }

    public InventoryResponse reserveStock(String itemId, int quantityToReserve) {

        if (quantityToReserve <= 0) {
            return new InventoryResponse(
                "ERROR",
                "Quantity must be greater than zero.",
                null
            );
        }

        InventoryItem item = inventoryDb.get(itemId.toUpperCase());

        if (item == null) {
            return new InventoryResponse("ERROR", "Item not found.", null);
        }

        synchronized (item) {
            if (item.getStockQuantity() >= quantityToReserve) {
                item.setStockQuantity(item.getStockQuantity() - quantityToReserve);
                return new InventoryResponse("SUCCESS", "Successfully reserved " + quantityToReserve + " items.", item);
            } else {
                return new InventoryResponse("ERROR", "Insufficient stock. Only " + item.getStockQuantity() + " left.",
                        item);
            }
        }
    }
}
