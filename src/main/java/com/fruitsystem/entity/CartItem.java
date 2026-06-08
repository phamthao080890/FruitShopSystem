/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.entity;

import java.io.Serializable;

// Represents a line item in the shopping cart with cached product name and calculated subtotal
public class CartItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private String cartItemId;
    private String productId;
    // Product name cached here so cart item remains valid even if product is deleted
    private String productName;
    private int quantity;
    private double unitPrice;
    private double discount;
    // Subtotal cached for display; recalculated when quantity/price/discount changes
    private double subtotal;

    public CartItem() {
    }

    public CartItem(String cartItemId, String productId, String productName,
                    int quantity, double unitPrice) {
        this.cartItemId = cartItemId;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.discount = 0;
        this.subtotal = calculateSubtotal();
    }

    // Getters and Setters
    public String getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(String cartItemId) {
        this.cartItemId = cartItemId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.subtotal = calculateSubtotal();
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
        this.subtotal = calculateSubtotal();
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
        this.subtotal = calculateSubtotal();
    }

    public double getSubtotal() {
        return subtotal;
    }

    // Calculate subtotal = (quantity * unitPrice) - discount
    private double calculateSubtotal() {
        return (quantity * unitPrice) - discount;
    }

    @Override
    public String toString() {
        return "CartItem{" +
                "cartItemId='" + cartItemId + '\'' +
                ", productName='" + productName + '\'' +
                ", quantity=" + quantity +
                ", unitPrice=" + unitPrice +
                ", discount=" + discount +
                ", subtotal=" + subtotal +
                '}';
    }
}
