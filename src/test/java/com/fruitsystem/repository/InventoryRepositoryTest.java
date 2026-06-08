/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.repository;

import com.fruitsystem.entity.Inventory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class InventoryRepositoryTest {

    private InventoryRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InventoryRepository();
    }

    @Test
    void testSaveAutoGeneratesUuidWhenInventoryIdIsNull() {
        Inventory inventory = new Inventory(null, "P001", 100, 10, 20);

        repository.save(inventory);

        assertNotNull(inventory.getInventoryId());
        assertFalse(inventory.getInventoryId().isEmpty());
    }

    @Test
    void testSaveKeepsProvidedInventoryIdWhenNonEmpty() {
        Inventory inventory = new Inventory("INV001", "P001", 100, 10, 20);

        repository.save(inventory);

        assertEquals("INV001", inventory.getInventoryId());
    }

    @Test
    void testFindByProductIdReturnsOptionalPresentWhenFound() {
        Inventory inventory = new Inventory("INV001", "P001", 100, 10, 20);
        repository.save(inventory);

        Optional<Inventory> found = repository.findByProductId("P001");

        assertTrue(found.isPresent());
        assertEquals(100, found.get().getQuantityOnHand());
    }

    @Test
    void testFindByProductIdReturnsOptionalEmptyWhenNotFound() {
        Optional<Inventory> found = repository.findByProductId("NONEXISTENT");

        assertFalse(found.isPresent());
    }

    @Test
    void testUpdateQuantityWithPositiveDeltaIncreasesStock() {
        Inventory inventory = new Inventory("INV001", "P001", 100, 10, 20);
        repository.save(inventory);

        repository.updateQuantity("P001", 50);

        Optional<Inventory> updated = repository.findByProductId("P001");
        assertEquals(150, updated.get().getQuantityOnHand());
    }

    @Test
    void testUpdateQuantityWithNegativeDeltaDecreasesStock() {
        Inventory inventory = new Inventory("INV001", "P001", 100, 10, 20);
        repository.save(inventory);

        repository.updateQuantity("P001", -30);

        Optional<Inventory> updated = repository.findByProductId("P001");
        assertEquals(70, updated.get().getQuantityOnHand());
    }

    @Test
    void testUpdateQuantityCanPushStockBelowZero() {
        // No guard: can go negative
        Inventory inventory = new Inventory("INV001", "P001", 50, 10, 20);
        repository.save(inventory);

        repository.updateQuantity("P001", -100);

        Optional<Inventory> updated = repository.findByProductId("P001");
        assertEquals(-50, updated.get().getQuantityOnHand());
    }

    @Test
    void testFindLowStockItemsReturnsOnlyLowStockItems() {
        Inventory low = new Inventory("INV001", "P001", 5, 10, 20);
        Inventory normal = new Inventory("INV002", "P002", 100, 10, 20);
        Inventory boundary = new Inventory("INV003", "P003", 10, 10, 20);
        repository.save(low);
        repository.save(normal);
        repository.save(boundary);

        var lowStockItems = repository.findLowStockItems();

        // Both low (5 < 10) and boundary (10 <= 10) should be included
        assertEquals(2, lowStockItems.size());
        assertTrue(lowStockItems.stream().anyMatch(i -> i.getProductId().equals("P001")));
        assertTrue(lowStockItems.stream().anyMatch(i -> i.getProductId().equals("P003")));
        assertFalse(lowStockItems.stream().anyMatch(i -> i.getProductId().equals("P002")));
    }

    @Test
    void testFindItemsNeedingReorderReturnsOnlyReorderItems() {
        Inventory needsReorder = new Inventory("INV001", "P001", 15, 10, 20);
        Inventory normal = new Inventory("INV002", "P002", 100, 10, 20);
        Inventory boundary = new Inventory("INV003", "P003", 20, 10, 20);
        repository.save(needsReorder);
        repository.save(normal);
        repository.save(boundary);

        var reorderItems = repository.findItemsNeedingReorder();

        // Both needsReorder (15 < 20) and boundary (20 <= 20) should be included
        assertEquals(2, reorderItems.size());
        assertTrue(reorderItems.stream().anyMatch(i -> i.getProductId().equals("P001")));
        assertTrue(reorderItems.stream().anyMatch(i -> i.getProductId().equals("P003")));
        assertFalse(reorderItems.stream().anyMatch(i -> i.getProductId().equals("P002")));
    }
}
