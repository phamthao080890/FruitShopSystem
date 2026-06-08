/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.service;

import com.fruitsystem.entity.Inventory;
import com.fruitsystem.repository.IInventoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock
    private IInventoryRepository mockRepository;

    private InventoryService service;

    @BeforeEach
    void setUp() {
        service = new InventoryService(mockRepository);
    }

    @Test
    void testCreateInventoryCallsRepositorySave() {
        Inventory inventory = new Inventory("INV001", "P001", 100, 10, 20);

        service.createInventory(inventory);

        verify(mockRepository, times(1)).save(inventory);
    }

    @Test
    void testHasSufficientStockFalseWhenProductAbsentFromInventory() {
        when(mockRepository.findByProductId("P001")).thenReturn(Optional.empty());

        boolean result = service.hassufficientStock("P001", 5);

        assertFalse(result);
    }

    @Test
    void testHasSufficientStockFalseWhenQuantityLessThanRequired() {
        Inventory inventory = new Inventory("INV001", "P001", 3, 10, 20);
        when(mockRepository.findByProductId("P001")).thenReturn(Optional.of(inventory));

        boolean result = service.hassufficientStock("P001", 5);

        assertFalse(result);
    }

    @Test
    void testHasSufficientStockTrueWhenQuantityEqualsRequired() {
        // Exact boundary: == is true
        Inventory inventory = new Inventory("INV001", "P001", 5, 10, 20);
        when(mockRepository.findByProductId("P001")).thenReturn(Optional.of(inventory));

        boolean result = service.hassufficientStock("P001", 5);

        assertTrue(result);
    }

    @Test
    void testHasSufficientStockTrueWhenQuantityGreaterThanRequired() {
        Inventory inventory = new Inventory("INV001", "P001", 100, 10, 20);
        when(mockRepository.findByProductId("P001")).thenReturn(Optional.of(inventory));

        boolean result = service.hassufficientStock("P001", 5);

        assertTrue(result);
    }

    @Test
    void testDeductStockHappyPath() {
        Inventory inventory = new Inventory("INV001", "P001", 100, 10, 20);
        when(mockRepository.findByProductId("P001")).thenReturn(Optional.of(inventory));

        service.deductStock("P001", 30);

        verify(mockRepository, times(1)).updateQuantity("P001", -30);
    }

    @Test
    void testDeductStockInsufficientThrowsException() {
        Inventory inventory = new Inventory("INV001", "P001", 10, 10, 20);
        when(mockRepository.findByProductId("P001")).thenReturn(Optional.of(inventory));

        assertThrows(IllegalStateException.class, () -> service.deductStock("P001", 20));
        verify(mockRepository, never()).updateQuantity(any(), anyInt());
    }

    @Test
    void testAddStockCallsRepositoryUpdateWithPositiveDelta() {
        service.addStock("P001", 50);

        verify(mockRepository, times(1)).updateQuantity("P001", 50);
    }

    @Test
    void testGetLowStockAlertsDelegateToRepository() {
        when(mockRepository.findLowStockItems()).thenReturn(java.util.List.of());

        service.getLowStockAlerts();

        verify(mockRepository, times(1)).findLowStockItems();
    }

    @Test
    void testGetReorderRequiredItemsDelegateToRepository() {
        when(mockRepository.findItemsNeedingReorder()).thenReturn(java.util.List.of());

        service.getReorderRequiredItems();

        verify(mockRepository, times(1)).findItemsNeedingReorder();
    }

    @Test
    void testUpdateMinimumLevelUpdatesWhenProductFound() {
        Inventory inventory = new Inventory("INV001", "P001", 100, 10, 20);
        when(mockRepository.findByProductId("P001")).thenReturn(Optional.of(inventory));

        service.updateMinimumLevel("P001", 15);

        assertEquals(15, inventory.getMinimumLevel());
    }

    @Test
    void testUpdateMinimumLevelSilentNoOpWhenProductNotFound() {
        when(mockRepository.findByProductId("P001")).thenReturn(Optional.empty());

        // Should not throw
        service.updateMinimumLevel("P001", 15);

        verify(mockRepository, times(1)).findByProductId("P001");
    }
}
