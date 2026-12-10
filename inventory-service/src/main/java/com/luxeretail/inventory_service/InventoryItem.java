
package com.luxeretail.inventory_service;

import jakarta.persistence.*;

@Entity
@Table(name = "inventory_items")
public class InventoryItem {

    @Id
    private String itemId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private int stockQuantity;

    private boolean isFlashSaleItem;

    @Column(nullable = false)
    private double price;

    public InventoryItem() {
    }

    public InventoryItem(
            String itemId,
            String name,
            int stockQuantity,
            boolean isFlashSaleItem,
            double price) {

        this.itemId = itemId;
        this.name = name;
        this.stockQuantity = stockQuantity;
        this.isFlashSaleItem = isFlashSaleItem;
        this.price = price;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public boolean isFlashSaleItem() {
        return isFlashSaleItem;
    }

    public void setFlashSaleItem(boolean flashSaleItem) {
        this.isFlashSaleItem = flashSaleItem;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
