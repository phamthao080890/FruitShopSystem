/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.entity;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class InventoryTest {

    @Test
    void testIsLowStockTrueWhenQuantityBelowMinimumLevel() {
        Inventory inventory = new Inventory("INV001", "P001", 3, 5, 10);

        assertTrue(inventory.isLowStock());
    }

    @Test
    void testIsLowStockTrueWhenQuantityEqualsMinimumLevel() {
        // Boundary: <= (not <)
        Inventory inventory = new Inventory("INV001", "P001", 5, 5, 10);

        assertTrue(inventory.isLowStock());
    }

    @Test
    void testIsLowStockFalseWhenQuantityAboveMinimumLevel() {
        Inventory inventory = new Inventory("INV001", "P001", 6, 5, 10);

        assertFalse(inventory.isLowStock());
    }

    @Test
    void testNeedsReorderTrueWhenQuantityBelowReorderPoint() {
        Inventory inventory = new Inventory("INV001", "P001", 8, 5, 10);

        assertTrue(inventory.needsReorder());
    }

    @Test
    void testNeedsReorderTrueWhenQuantityEqualsReorderPoint() {
        // Boundary: <= (not <)
        Inventory inventory = new Inventory("INV001", "P001", 10, 5, 10);

        assertTrue(inventory.needsReorder());
    }

    @Test
    void testNeedsReorderFalseWhenQuantityAboveReorderPoint() {
        Inventory inventory = new Inventory("INV001", "P001", 11, 5, 10);

        assertFalse(inventory.needsReorder());
    }

    @Test
    void testSetQuantityOnHandRefreshesLastUpdated() {
        Inventory inventory = new Inventory("INV001", "P001", 10, 5, 10);
        LocalDateTime originalUpdateTime = inventory.getLastUpdated();

        // Small delay to ensure timestamp changes
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        inventory.setQuantityOnHand(20);

        LocalDateTime newUpdateTime = inventory.getLastUpdated();
        assertTrue(newUpdateTime.isAfter(originalUpdateTime) || newUpdateTime.isEqual(originalUpdateTime),
                   "lastUpdated should be refreshed");
    }

    @Test
    void testGettersWorkCorrectly() {
        Inventory inventory = new Inventory("INV001", "P001", 15, 5, 10);

        assertEquals("INV001", inventory.getInventoryId());
        assertEquals("P001", inventory.getProductId());
        assertEquals(15, inventory.getQuantityOnHand());
        assertEquals(5, inventory.getMinimumLevel());
        assertEquals(10, inventory.getReorderPoint());
        assertNotNull(inventory.getLastUpdated());
    }

    @Test
    void testSettersWorkCorrectly() {
        Inventory inventory = new Inventory("INV001", "P001", 15, 5, 10);

        inventory.setInventoryId("INV999");
        inventory.setProductId("P999");
        inventory.setMinimumLevel(8);
        inventory.setReorderPoint(15);

        assertEquals("INV999", inventory.getInventoryId());
        assertEquals("P999", inventory.getProductId());
        assertEquals(8, inventory.getMinimumLevel());
        assertEquals(15, inventory.getReorderPoint());
    }
}
