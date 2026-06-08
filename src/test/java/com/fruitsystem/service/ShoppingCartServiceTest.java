/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.service;

import com.fruitsystem.entity.CartItem;
import com.fruitsystem.entity.Product;
import com.fruitsystem.repository.IInventoryRepository;
import com.fruitsystem.repository.IProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ShoppingCartServiceTest {

    @Mock
    private IProductService mockProductService;

    @Mock
    private IInventoryService mockInventoryService;

    private ShoppingCartService service;

    @BeforeEach
    void setUp() {
        service = new ShoppingCartService(mockProductService, mockInventoryService);
    }

    private CartItem findCartItemByProductId(String productId) {
        return service.getCartItems().stream()
                .filter(item -> item.getProductId().equals(productId))
                .findFirst()
                .orElse(null);
    }

    @Test
    void testAddToCartSuccess() {
        when(mockProductService.getProductById("P001")).thenReturn(Optional.of(
                new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                           "APPLE-001", 15000, 25000, 20000)));
        when(mockInventoryService.hassufficientStock("P001", 5)).thenReturn(true);

        service.addToCart("P001", 5, 25000);

        var cartItems = service.getCartItems();
        assertEquals(1, cartItems.size());
        var item = cartItems.stream().filter(i -> i.getProductId().equals("P001")).findFirst();
        assertTrue(item.isPresent());
        assertEquals(5, item.get().getQuantity());
    }

    @Test
    void testAddToCartProductNotFoundThrowsException() {
        when(mockProductService.getProductById("NONEXISTENT"))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                    () -> service.addToCart("NONEXISTENT", 5, 25000));

        var cartItems = service.getCartItems();
        assertEquals(0, cartItems.size());
    }

    @Test
    void testAddToCartInsufficientStockThrowsException() {
        when(mockProductService.getProductById("P001")).thenReturn(Optional.of(
                new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                           "APPLE-001", 15000, 25000, 20000)));
        when(mockInventoryService.hassufficientStock("P001", 100)).thenReturn(false);

        assertThrows(IllegalStateException.class,
                    () -> service.addToCart("P001", 100, 25000));

        var cartItems = service.getCartItems();
        assertEquals(0, cartItems.size());
    }

    @Test
    void testAddToCartSameProductIdReplaces() {
        // Adding same product twice should replace, not accumulate
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                     "APPLE-001", 15000, 25000, 20000);
        when(mockProductService.getProductById("P001")).thenReturn(Optional.of(product));
        when(mockInventoryService.hassufficientStock("P001", 5)).thenReturn(true);
        when(mockInventoryService.hassufficientStock("P001", 10)).thenReturn(true);

        service.addToCart("P001", 5, 25000);
        var cartItemsAfterFirst = service.getCartItems();
        assertEquals(1, cartItemsAfterFirst.size());
        assertEquals(5, findCartItemByProductId("P001").getQuantity());

        service.addToCart("P001", 10, 25000);
        var cartItemsAfterSecond = service.getCartItems();
        assertEquals(1, cartItemsAfterSecond.size());
        assertEquals(10, findCartItemByProductId("P001").getQuantity());
    }

    @Test
    void testRemoveFromCartExisting() {
        when(mockProductService.getProductById("P001")).thenReturn(Optional.of(
                new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                           "APPLE-001", 15000, 25000, 20000)));
        when(mockInventoryService.hassufficientStock("P001", 5)).thenReturn(true);
        service.addToCart("P001", 5, 25000);

        service.removeFromCart("P001");

        var cartItems = service.getCartItems();
        assertEquals(0, cartItems.size());
    }

    @Test
    void testRemoveFromCartNonExistentSilentNoOp() {
        // Should not throw
        service.removeFromCart("NONEXISTENT");

        var cartItems = service.getCartItems();
        assertEquals(0, cartItems.size());
    }

    @Test
    void testUpdateQuantitySufficientStock() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                     "APPLE-001", 15000, 25000, 20000);
        when(mockProductService.getProductById("P001")).thenReturn(Optional.of(product));
        when(mockInventoryService.hassufficientStock("P001", 5)).thenReturn(true);
        when(mockInventoryService.hassufficientStock("P001", 10)).thenReturn(true);

        service.addToCart("P001", 5, 25000);
        service.updateQuantity("P001", 10);

        assertEquals(10, findCartItemByProductId("P001").getQuantity());
    }

    @Test
    void testUpdateQuantityInsufficientStockSilentlyDoesNothing() {
        // No exception thrown; silently fails
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                     "APPLE-001", 15000, 25000, 20000);
        when(mockProductService.getProductById("P001")).thenReturn(Optional.of(product));
        when(mockInventoryService.hassufficientStock("P001", 5)).thenReturn(true);
        when(mockInventoryService.hassufficientStock("P001", 100)).thenReturn(false);

        service.addToCart("P001", 5, 25000);
        service.updateQuantity("P001", 100);

        assertEquals(5, findCartItemByProductId("P001").getQuantity());
    }

    @Test
    void testUpdateQuantityNonExistentProductIdSilentNoOp() {
        service.updateQuantity("NONEXISTENT", 10);

        var cartItems = service.getCartItems();
        assertEquals(0, cartItems.size());
    }

    @Test
    void testApplyDiscountExistingItem() {
        when(mockProductService.getProductById("P001")).thenReturn(Optional.of(
                new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                           "APPLE-001", 15000, 25000, 20000)));
        when(mockInventoryService.hassufficientStock("P001", 5)).thenReturn(true);
        service.addToCart("P001", 5, 25000);

        service.applyDiscount("P001", 10000);

        assertEquals(10000, findCartItemByProductId("P001").getDiscount());
    }

    @Test
    void testApplyDiscountNonExistentItemSilentNoOp() {
        service.applyDiscount("NONEXISTENT", 5000);

        var cartItems = service.getCartItems();
        assertEquals(0, cartItems.size());
    }

    @Test
    void testGetCartTotalSumsAllSubtotals() {
        when(mockProductService.getProductById("P001")).thenReturn(Optional.of(
                new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                           "APPLE-001", 15000, 25000, 20000)));
        when(mockProductService.getProductById("P002")).thenReturn(Optional.of(
                new Product("P002", "Cam Valencia", "Nhập khẩu", "SKU-002",
                           "ORANGE-002", 12000, 30000, 25000)));
        when(mockInventoryService.hassufficientStock("P001", 5)).thenReturn(true);
        when(mockInventoryService.hassufficientStock("P002", 3)).thenReturn(true);

        service.addToCart("P001", 5, 25000);
        service.addToCart("P002", 3, 30000);

        double total = service.getCartTotal();
        double expected = (5 * 25000) + (3 * 30000);
        assertEquals(expected, total);
    }

    @Test
    void testGetCartTotalEmptyCart() {
        double total = service.getCartTotal();
        assertEquals(0.0, total);
    }

    @Test
    void testClearCart() {
        when(mockProductService.getProductById("P001")).thenReturn(Optional.of(
                new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                           "APPLE-001", 15000, 25000, 20000)));
        when(mockInventoryService.hassufficientStock("P001", 5)).thenReturn(true);
        service.addToCart("P001", 5, 25000);

        service.clearCart();

        var cartItems = service.getCartItems();
        assertEquals(0, cartItems.size());
        assertEquals(0, service.getCartItemCount());
    }

    @Test
    void testGetCartItemCountReturnsDistinctProducts() {
        when(mockProductService.getProductById("P001")).thenReturn(Optional.of(
                new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                           "APPLE-001", 15000, 25000, 20000)));
        when(mockProductService.getProductById("P002")).thenReturn(Optional.of(
                new Product("P002", "Cam Valencia", "Nhập khẩu", "SKU-002",
                           "ORANGE-002", 12000, 30000, 25000)));
        when(mockInventoryService.hassufficientStock("P001", 5)).thenReturn(true);
        when(mockInventoryService.hassufficientStock("P002", 3)).thenReturn(true);

        service.addToCart("P001", 5, 25000);
        service.addToCart("P002", 3, 30000);

        // Count is number of distinct products, not total quantity
        assertEquals(2, service.getCartItemCount());
    }
}
