/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

// Tracks stock levels with alerts for low inventory and reorder thresholds
public class Inventory implements Serializable {
    private static final long serialVersionUID = 1L;

    private String inventoryId;
    private String productId;
    private int quantityOnHand;
    // Trigger for "low stock" alerts shown on dashboard
    private int minimumLevel;
    // Trigger for "needs reordering" - should be higher than minimumLevel
    private int reorderPoint;
    // Updated whenever stock changes for audit tracking
    private LocalDateTime lastUpdated;

    public Inventory() {
    }

    public Inventory(String inventoryId, String productId, int quantityOnHand,
                     int minimumLevel, int reorderPoint) {
        this.inventoryId = inventoryId;
        this.productId = productId;
        this.quantityOnHand = quantityOnHand;
        this.minimumLevel = minimumLevel;
        this.reorderPoint = reorderPoint;
        this.lastUpdated = LocalDateTime.now();
    }

    // Getters and Setters
    public String getInventoryId() {
        return inventoryId;
    }

    public void setInventoryId(String inventoryId) {
        this.inventoryId = inventoryId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public int getQuantityOnHand() {
        return quantityOnHand;
    }

    public void setQuantityOnHand(int quantityOnHand) {
        this.quantityOnHand = quantityOnHand;
        this.lastUpdated = LocalDateTime.now();
    }

    public int getMinimumLevel() {
        return minimumLevel;
    }

    public void setMinimumLevel(int minimumLevel) {
        this.minimumLevel = minimumLevel;
    }

    public int getReorderPoint() {
        return reorderPoint;
    }

    public void setReorderPoint(int reorderPoint) {
        this.reorderPoint = reorderPoint;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public boolean isLowStock() {
        return quantityOnHand <= minimumLevel;
    }

    public boolean needsReorder() {
        return quantityOnHand <= reorderPoint;
    }

    @Override
    public String toString() {
        return "Inventory{" +
                "inventoryId='" + inventoryId + '\'' +
                ", productId='" + productId + '\'' +
                ", quantityOnHand=" + quantityOnHand +
                ", minimumLevel=" + minimumLevel +
                ", needsReorder=" + needsReorder() +
                '}';
    }
}
