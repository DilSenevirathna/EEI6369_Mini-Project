
package com.luxeretail.inventory_service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InventoryDataInitializer
        implements CommandLineRunner {

    private final InventoryRepository inventoryRepository;

    public InventoryDataInitializer(
            InventoryRepository inventoryRepository) {

        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public void run(String... args) {

        addIfMissing(new InventoryItem(
            "IPHONE15", "iPhone 15 Pro Max",
            50, true, 1199.99
        ));

        addIfMissing(new InventoryItem(
            "PS5", "PlayStation 5",
            0, true, 499.99
        ));

        addIfMissing(new InventoryItem(
            "MACBOOK", "MacBook Air M3",
            12, true, 999.00
        ));
    }

    private void addIfMissing(InventoryItem item) {
        if (!inventoryRepository.existsById(
                item.getItemId())) {
            inventoryRepository.save(item);
        }
    }
}
