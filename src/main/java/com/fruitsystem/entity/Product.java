/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

// Represents a fruit product with pricing for different market segments
public class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private String productId;
    private String productName;
    private String category;
    private String skuCode;
    private String barcodeCode;
    // Three price tiers: import cost, individual retail, bulk wholesale
    private double importPrice;
    private double retailPrice;
    private double wholesalePrice;
    private String description;
    private String imageUrl;
    // Track creation and last modification for audit purposes
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Product() {
    }

    // Backward compatible constructor without image support
    public Product(String productId, String productName, String category,
                   String skuCode, String barcodeCode,
                   double importPrice, double retailPrice, double wholesalePrice) {
        this(productId, productName, category, skuCode, barcodeCode,
             importPrice, retailPrice, wholesalePrice, null);
    }

    // Full constructor initializes timestamps at creation
    public Product(String productId, String productName, String category,
                   String skuCode, String barcodeCode,
                   double importPrice, double retailPrice, double wholesalePrice,
                   String imageUrl) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.skuCode = skuCode;
        this.barcodeCode = barcodeCode;
        this.importPrice = importPrice;
        this.retailPrice = retailPrice;
        this.wholesalePrice = wholesalePrice;
        this.imageUrl = imageUrl;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSkuCode() {
        return skuCode;
    }

    public void setSkuCode(String skuCode) {
        this.skuCode = skuCode;
    }

    public String getBarcodeCode() {
        return barcodeCode;
    }

    public void setBarcodeCode(String barcodeCode) {
        this.barcodeCode = barcodeCode;
    }

    public double getImportPrice() {
        return importPrice;
    }

    public void setImportPrice(double importPrice) {
        this.importPrice = importPrice;
    }

    public double getRetailPrice() {
        return retailPrice;
    }

    public void setRetailPrice(double retailPrice) {
        this.retailPrice = retailPrice;
    }

    public double getWholesalePrice() {
        return wholesalePrice;
    }

    public void setWholesalePrice(double wholesalePrice) {
        this.wholesalePrice = wholesalePrice;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId='" + productId + '\'' +
                ", productName='" + productName + '\'' +
                ", category='" + category + '\'' +
                ", retailPrice=" + retailPrice +
                ", wholesalePrice=" + wholesalePrice +
                '}';
    }
}
