/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void test8ArgConstructorSetsImageUrlToNull() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);

        assertNull(product.getImageUrl());
        assertEquals("P001", product.getProductId());
        assertEquals("Táo Mỹ", product.getProductName());
    }

    @Test
    void test9ArgConstructorSetsAllFields() {
        String imageUrl = "https://images.unsplash.com/photo-1560806674-7d1e2e8c9f3e";
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000, imageUrl);

        assertEquals("P001", product.getProductId());
        assertEquals("Táo Mỹ", product.getProductName());
        assertEquals(15000, product.getImportPrice());
        assertEquals(25000, product.getRetailPrice());
        assertEquals(20000, product.getWholesalePrice());
        assertEquals(imageUrl, product.getImageUrl());
        assertNotNull(product.getCreatedAt());
        assertNotNull(product.getUpdatedAt());
    }

    @Test
    void testSetterRoundTripProductId() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);

        product.setProductId("P999");
        assertEquals("P999", product.getProductId());
    }

    @Test
    void testSetterRoundTripProductName() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);

        product.setProductName("Cam Valencia");
        assertEquals("Cam Valencia", product.getProductName());
    }

    @Test
    void testSetterRoundTripImageUrl() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);

        String imageUrl = "https://images.unsplash.com/photo-new";
        product.setImageUrl(imageUrl);
        assertEquals(imageUrl, product.getImageUrl());
    }

    @Test
    void testSetterRoundTripPrices() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);

        product.setImportPrice(16000);
        product.setRetailPrice(26000);
        product.setWholesalePrice(21000);

        assertEquals(16000, product.getImportPrice());
        assertEquals(26000, product.getRetailPrice());
        assertEquals(21000, product.getWholesalePrice());
    }
}
