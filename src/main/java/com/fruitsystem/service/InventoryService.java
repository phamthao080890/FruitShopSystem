/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.service;

import com.fruitsystem.entity.Inventory;
import com.fruitsystem.repository.IInventoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.Optional;

// Manages inventory levels and tracks stock alerts
@Service
public class InventoryService implements IInventoryService {
    private static final Logger logger = LoggerFactory.getLogger(InventoryService.class);

    @Autowired
    private IInventoryRepository inventoryRepository;

    public InventoryService() {
    }

    // Constructor injection for testing
    public InventoryService(IInventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public void createInventory(Inventory inventory) {
        inventoryRepository.save(inventory);
        logger.info("Inventory created for product: {}", inventory.getProductId());
    }

    @Override
    public Optional<Inventory> getInventoryByProductId(String productId) {
        return inventoryRepository.findByProductId(productId);
    }

    // Check if enough stock available for requested quantity
    @Override
    public boolean hassufficientStock(String productId, int requiredQuantity) {
        Optional<Inventory> inventory = getInventoryByProductId(productId);
        if (!inventory.isPresent()) {
            logger.warn("Product not found in inventory: {}", productId);
            return false;
        }

        int currentStock = inventory.get().getQuantityOnHand();
        if (currentStock < requiredQuantity) {
            logger.warn("Insufficient stock. ProductId: {}, Available: {}, Required: {}",
                       productId, currentStock, requiredQuantity);
            return false;
        }

        return true;
    }

    // Reduce stock during checkout and warn if level drops below minimum
    @Override
    public void deductStock(String productId, int quantity) {
        if (!hassufficientStock(productId, quantity)) {
            throw new IllegalStateException("Cannot deduct: insufficient stock");
        }

        inventoryRepository.updateQuantity(productId, -quantity);

        // Check if we just went below minimum level
        Optional<Inventory> updated = getInventoryByProductId(productId);
        if (updated.isPresent() && updated.get().isLowStock()) {
            logger.warn("Stock for product {} is below minimum level!", productId);
        }

        logger.info("Stock deducted. Product: {}, Quantity: {}", productId, quantity);
    }

    @Override
    public void addStock(String productId, int quantity) {
        inventoryRepository.updateQuantity(productId, quantity);
        logger.info("Stock added. Product: {}, Quantity: {}", productId, quantity);
    }

    @Override
    public List<Inventory> getLowStockAlerts() {
        List<Inventory> lowStockItems = inventoryRepository.findLowStockItems();
        if (!lowStockItems.isEmpty()) {
            logger.warn("Low stock items found: {}", lowStockItems.size());
        }
        return lowStockItems;
    }

    @Override
    public List<Inventory> getReorderRequiredItems() {
        List<Inventory> reorderItems = inventoryRepository.findItemsNeedingReorder();
        if (!reorderItems.isEmpty()) {
            logger.warn("Items needing reorder: {}", reorderItems.size());
        }
        return reorderItems;
    }

    @Override
    public void updateMinimumLevel(String productId, int newMinimum) {
        Optional<Inventory> inventory = getInventoryByProductId(productId);
        if (inventory.isPresent()) {
            inventory.get().setMinimumLevel(newMinimum);
            inventoryRepository.update(inventory.get());
            logger.info("Minimum level updated. Product: {}, New Minimum: {}", productId, newMinimum);
        }
    }
}
