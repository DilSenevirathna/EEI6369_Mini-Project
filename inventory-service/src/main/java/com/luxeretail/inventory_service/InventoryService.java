package com.luxeretail.inventory_service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Locale;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Transactional(readOnly = true)
    public InventoryResponse checkStock(String itemId) {

        InventoryItem item = inventoryRepository
                .findById(itemId.toUpperCase(Locale.ROOT))
                .orElse(null);

        if (item == null) {
            return new InventoryResponse(
                "ERROR", "Item not found in catalog.", null);
        }

        if (item.getStockQuantity() > 0) {
            return new InventoryResponse(
                "SUCCESS",
                "Item is available for immediate purchase.",
                item);
        }

        return new InventoryResponse(
            "OUT_OF_STOCK",
            "This flash sale item is sold out.",
            item);
    }

    @Transactional
    public InventoryResponse reserveStock(
            String itemId, int quantityToReserve) {

        if (quantityToReserve <= 0) {
            return new InventoryResponse(
                "ERROR",
                "Quantity must be greater than zero.",
                null);
        }

        InventoryItem item = inventoryRepository
                .findByItemIdForUpdate(
                    itemId.toUpperCase(Locale.ROOT))
                .orElse(null);

        if (item == null) {
            return new InventoryResponse(
                "ERROR", "Item not found.", null);
        }

        if (item.getStockQuantity() >= quantityToReserve) {

            item.setStockQuantity(
                item.getStockQuantity() - quantityToReserve);

            inventoryRepository.save(item);

            return new InventoryResponse(
                "SUCCESS",
                "Successfully reserved "
                    + quantityToReserve + " items.",
                item);
        }

        return new InventoryResponse(
            "ERROR",
            "Insufficient stock. Only "
                + item.getStockQuantity() + " left.",
            item);
    }
}