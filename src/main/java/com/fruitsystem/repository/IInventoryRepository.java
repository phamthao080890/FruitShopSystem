/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.repository;

import com.fruitsystem.entity.Inventory;
import java.util.List;
import java.util.Optional;

/**
 * Inventory-specific repository interface
 */
public interface IInventoryRepository extends IRepository<Inventory, String> {
    Optional<Inventory> findByProductId(String productId);
    List<Inventory> findLowStockItems();
    List<Inventory> findItemsNeedingReorder();
    void updateQuantity(String productId, int quantityChange);
}
