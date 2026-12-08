package com.luxeretail.inventory_service;

public class InventoryResponse {
    private String status;
    private String message;
    private InventoryItem item;
    private long timestamp;

    public InventoryResponse(String status, String message, InventoryItem item) {
        this.status = status;
        this.message = message;
        this.item = item;
        this.timestamp = System.currentTimeMillis();
    }

    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public InventoryItem getItem() { return item; }
    public long getTimestamp() { return timestamp; }
}