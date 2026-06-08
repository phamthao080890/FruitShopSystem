/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.service;

import com.fruitsystem.entity.CartItem;
import java.util.List;

/**
 * Shopping Cart Service interface
 */
public interface IShoppingCartService {
    void addToCart(String productId, int quantity, double price);
    void removeFromCart(String productId);
    void updateQuantity(String productId, int quantity);
    void applyDiscount(String productId, double discountAmount);
    List<CartItem> getCartItems();
    double getCartTotal();
    void clearCart();
    int getCartItemCount();
    void displayCart();
}
