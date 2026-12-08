package com.luxeretail.inventory_service;

public class InventoryItem {
    private String itemId;
    private String name;
    private int stockQuantity;
    private boolean isFlashSaleItem;
    private double price;

    public InventoryItem(String itemId, String name, int stockQuantity, boolean isFlashSaleItem, double price) {
        this.itemId = itemId;
        this.name = name;
        this.stockQuantity = stockQuantity;
        this.isFlashSaleItem = isFlashSaleItem;
        this.price = price;
    }

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

    public boolean isFlashSaleItem() { return isFlashSaleItem; }
    public void setFlashSaleItem(boolean flashSaleItem) { isFlashSaleItem = flashSaleItem; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}