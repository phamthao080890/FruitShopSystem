/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CartItemTest {

    @Test
    void testConstructorCalculatesSubtotalWithZeroDiscount() {
        CartItem item = new CartItem("CI001", "P001", "Táo Mỹ", 5, 25000);

        assertEquals(5 * 25000, item.getSubtotal());
        assertEquals(125000, item.getSubtotal());
    }

    @Test
    void testSetQuantityRecalculatesSubtotal() {
        CartItem item = new CartItem("CI001", "P001", "Táo Mỹ", 5, 25000);

        item.setQuantity(10);
        assertEquals(10 * 25000, item.getSubtotal());
        assertEquals(250000, item.getSubtotal());
    }

    @Test
    void testSetUnitPriceRecalculatesSubtotal() {
        CartItem item = new CartItem("CI001", "P001", "Táo Mỹ", 5, 25000);

        item.setUnitPrice(30000);
        assertEquals(5 * 30000, item.getSubtotal());
        assertEquals(150000, item.getSubtotal());
    }

    @Test
    void testSetDiscountRecalculatesSubtotal() {
        CartItem item = new CartItem("CI001", "P001", "Táo Mỹ", 5, 25000);
        assertEquals(125000, item.getSubtotal());

        item.setDiscount(25000);
        assertEquals((5 * 25000) - 25000, item.getSubtotal());
        assertEquals(100000, item.getSubtotal());
    }

    @Test
    void testDiscountLargerThanTotalResultsInNegativeSubtotal() {
        CartItem item = new CartItem("CI001", "P001", "Táo Mỹ", 5, 25000);

        // No guard on discount; can go negative
        item.setDiscount(200000);
        assertEquals((5 * 25000) - 200000, item.getSubtotal());
        assertEquals(-75000, item.getSubtotal());
    }

    @Test
    void testZeroQuantityResultsInZeroSubtotal() {
        CartItem item = new CartItem("CI001", "P001", "Táo Mỹ", 5, 25000);

        item.setQuantity(0);
        assertEquals(0, item.getSubtotal());
    }

    @Test
    void testMultipleSubtotalRecalculations() {
        CartItem item = new CartItem("CI001", "P001", "Táo Mỹ", 2, 20000);
        assertEquals(40000, item.getSubtotal());

        item.setQuantity(3);
        assertEquals(60000, item.getSubtotal());

        item.setUnitPrice(25000);
        assertEquals(75000, item.getSubtotal());

        item.setDiscount(5000);
        assertEquals(70000, item.getSubtotal());
    }

    @Test
    void testSetProductNameOnly() {
        CartItem item = new CartItem("CI001", "P001", "Táo Mỹ", 5, 25000);

        item.setProductName("Cam Valencia");
        assertEquals("Cam Valencia", item.getProductName());
    }
}
