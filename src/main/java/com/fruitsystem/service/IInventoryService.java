/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.service;

import com.fruitsystem.entity.Inventory;
import java.util.List;
import java.util.Optional;

/**
 * Inventory Service interface - defines business logic for stock management
 */
public interface IInventoryService {
    void createInventory(Inventory inventory);
    Optional<Inventory> getInventoryByProductId(String productId);
    boolean hassufficientStock(String productId, int requiredQuantity);
    void deductStock(String productId, int quantity);
    void addStock(String productId, int quantity);
    List<Inventory> getLowStockAlerts();
    List<Inventory> getReorderRequiredItems();
    void updateMinimumLevel(String productId, int newMinimum);
}
