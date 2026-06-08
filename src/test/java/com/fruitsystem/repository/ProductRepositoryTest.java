/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.repository;

import com.fruitsystem.entity.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class ProductRepositoryTest {

    private ProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new ProductRepository();
    }

    @Test
    void testSaveAutoGeneratesUuidWhenProductIdIsNull() {
        Product product = new Product(null, "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                       "APPLE-001", 15000, 25000, 20000);

        repository.save(product);

        assertNotNull(product.getProductId());
        assertFalse(product.getProductId().isEmpty());
    }

    @Test
    void testSaveAutoGeneratesUuidWhenProductIdIsEmpty() {
        Product product = new Product("", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);

        repository.save(product);

        assertNotNull(product.getProductId());
        assertFalse(product.getProductId().isEmpty());
    }

    @Test
    void testSaveKeepsProvidedProductIdWhenNonEmpty() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);

        repository.save(product);

        assertEquals("P001", product.getProductId());
    }

    @Test
    void testFindByIdReturnsOptionalPresentWhenFound() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);
        repository.save(product);

        Optional<Product> found = repository.findById("P001");

        assertTrue(found.isPresent());
        assertEquals("Táo Mỹ", found.get().getProductName());
    }

    @Test
    void testFindByIdReturnsOptionalEmptyWhenNotFound() {
        Optional<Product> found = repository.findById("NONEXISTENT");

        assertFalse(found.isPresent());
    }

    @Test
    void testFindAllReturnsAllSavedProducts() {
        Product p1 = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                 "APPLE-001", 15000, 25000, 20000);
        Product p2 = new Product("P002", "Cam Valencia", "Nhập khẩu", "SKU-002",
                                 "ORANGE-002", 12000, 20000, 18000);
        repository.save(p1);
        repository.save(p2);

        var allProducts = repository.findAll();

        assertEquals(2, allProducts.size());
    }

    @Test
    void testUpdateOverwritesExistingProduct() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);
        repository.save(product);

        product.setProductName("Táo Mỹ Đỏ");
        repository.update(product);

        Optional<Product> updated = repository.findById("P001");
        assertEquals("Táo Mỹ Đỏ", updated.get().getProductName());
    }

    @Test
    void testUpdateSilentlyNoOpsForUnknownId() {
        Product product = new Product("UNKNOWN", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);

        // Should not throw; should silently do nothing
        repository.update(product);

        Optional<Product> found = repository.findById("UNKNOWN");
        assertFalse(found.isPresent());
    }

    @Test
    void testDeleteRemovesProduct() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);
        repository.save(product);

        repository.delete("P001");

        Optional<Product> found = repository.findById("P001");
        assertFalse(found.isPresent());
    }

    @Test
    void testFindByNameCaseInsensitive() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);
        repository.save(product);

        Optional<Product> found = repository.findByName("táo mỹ");

        assertTrue(found.isPresent());
    }

    @Test
    void testFindByBarcodeCaseSensitive() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);
        repository.save(product);

        Optional<Product> found = repository.findByBarcodeCode("APPLE-001");
        assertTrue(found.isPresent());

        Optional<Product> notFound = repository.findByBarcodeCode("apple-001");
        assertFalse(notFound.isPresent());
    }

    @Test
    void testFindByCategoryCaseInsensitive() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "APPLE-001", 15000, 25000, 20000);
        repository.save(product);

        var found = repository.findByCategory("nhập khẩu");

        assertEquals(1, found.size());
    }
}
