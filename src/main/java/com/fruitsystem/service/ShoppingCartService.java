/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.service;

import com.fruitsystem.entity.CartItem;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.annotation.SessionScope;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.*;

// Shopping cart with one instance per HTTP session
// Each user session gets their own isolated cart
@Service
@SessionScope
public class ShoppingCartService implements IShoppingCartService {
    private static final Logger logger = LoggerFactory.getLogger(ShoppingCartService.class);

    // Store cart items by product ID (one item per product)
    private final Map<String, CartItem> cartItems = new HashMap<>();

    @Autowired
    private IProductService productService;

    @Autowired
    private IInventoryService inventoryService;

    public ShoppingCartService() {
    }

    // Constructor injection for testing
    public ShoppingCartService(IProductService productService, IInventoryService inventoryService) {
        this.productService = productService;
        this.inventoryService = inventoryService;
    }

    @Override
    public void addToCart(String productId, int quantity, double price) {
        // Verify product still exists (may have been deleted after page load)
        var product = productService.getProductById(productId);
        if (!product.isPresent()) {
            logger.warn("Product not found: {}", productId);
            throw new IllegalArgumentException("Product does not exist");
        }

        // Check stock availability before adding
        if (!inventoryService.hassufficientStock(productId, quantity)) {
            throw new IllegalStateException("Cannot add to cart: insufficient stock");
        }

        // Cache product name for cart display (in case product is deleted later)
        String cartItemId = UUID.randomUUID().toString();
        CartItem cartItem = new CartItem(cartItemId, productId,
                product.get().getProductName(), quantity, price);

        cartItems.put(productId, cartItem);
        logger.info("Added to cart: {} x{} @ {}", product.get().getProductName(), quantity, price);
    }

    @Override
    public void removeFromCart(String productId) {
        if (cartItems.remove(productId) != null) {
            logger.info("Removed from cart: {}", productId);
        }
    }

    @Override
    public void updateQuantity(String productId, int quantity) {
        CartItem item = cartItems.get(productId);
        if (item != null) {
            if (!inventoryService.hassufficientStock(productId, quantity)) {
                logger.warn("Cannot update: insufficient stock for quantity {}", quantity);
                return;
            }
            item.setQuantity(quantity);
            logger.info("Updated quantity for {} to {}", item.getProductName(), quantity);
        }
    }

    @Override
    public void applyDiscount(String productId, double discountAmount) {
        CartItem item = cartItems.get(productId);
        if (item != null) {
            item.setDiscount(discountAmount);
            logger.info("Discount applied: {}", discountAmount);
        }
    }

    @Override
    public List<CartItem> getCartItems() {
        return new ArrayList<>(cartItems.values());
    }

    @Override
    public double getCartTotal() {
        return cartItems.values().stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum();
    }

    @Override
    public void clearCart() {
        cartItems.clear();
        logger.info("Cart cleared");
    }

    @Override
    public int getCartItemCount() {
        return cartItems.size();
    }

    @Override
    public void displayCart() {
        logger.info("Cart has {} items, total: {}", cartItems.size(), getCartTotal());
    }
}
