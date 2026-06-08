/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.service;

import com.fruitsystem.entity.Product;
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
class ProductServiceTest {

    @Mock
    private IProductRepository mockRepository;

    private ProductService service;

    @BeforeEach
    void setUp() {
        service = new ProductService(mockRepository);
    }

    private Product buildValidProduct(String id, String name) {
        return new Product(id, name, "Nhập khẩu", "SKU-001",
                          "BARCODE-001", 15000, 25000, 20000);
    }

    @Test
    void testCreateProductCallsRepositorySave() {
        Product product = buildValidProduct("P001", "Táo Mỹ");

        service.createProduct(product);

        verify(mockRepository, times(1)).save(product);
    }

    @Test
    void testCreateProductWithNullNameThrowsException() {
        Product product = new Product("P001", null, "Nhập khẩu", "SKU-001",
                                      "BARCODE-001", 15000, 25000, 20000);

        assertThrows(IllegalArgumentException.class, () -> service.createProduct(product));
        verify(mockRepository, never()).save(any());
    }

    @Test
    void testCreateProductWithEmptyNameThrowsException() {
        Product product = buildValidProduct("P001", "");

        assertThrows(IllegalArgumentException.class, () -> service.createProduct(product));
        verify(mockRepository, never()).save(any());
    }

    @Test
    void testCreateProductWithNegativeRetailPriceThrowsException() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "BARCODE-001", 15000, -25000, 20000);

        assertThrows(IllegalArgumentException.class, () -> service.createProduct(product));
    }

    @Test
    void testCreateProductWithZeroRetailPriceThrowsException() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "BARCODE-001", 15000, 0, 20000);

        assertThrows(IllegalArgumentException.class, () -> service.createProduct(product));
    }

    @Test
    void testCreateProductWithNegativeWholesalePriceThrowsException() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "BARCODE-001", 15000, 25000, -20000);

        assertThrows(IllegalArgumentException.class, () -> service.createProduct(product));
    }

    @Test
    void testCreateProductWithZeroWholesalePriceThrowsException() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "BARCODE-001", 15000, 25000, 0);

        assertThrows(IllegalArgumentException.class, () -> service.createProduct(product));
    }

    @Test
    void testCreateProductWithNullSkuCodeThrowsException() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", null,
                                      "BARCODE-001", 15000, 25000, 20000);

        assertThrows(IllegalArgumentException.class, () -> service.createProduct(product));
    }

    @Test
    void testCreateProductWithEmptySkuCodeThrowsException() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "",
                                      "BARCODE-001", 15000, 25000, 20000);

        assertThrows(IllegalArgumentException.class, () -> service.createProduct(product));
    }

    @Test
    void testUpdateProductValidCallsRepositoryUpdate() {
        Product product = buildValidProduct("P001", "Táo Mỹ");

        service.updateProduct(product);

        verify(mockRepository, times(1)).update(product);
    }

    @Test
    void testUpdateProductInvalidThrowsException() {
        Product product = buildValidProduct("P001", "");

        assertThrows(IllegalArgumentException.class, () -> service.updateProduct(product));
        verify(mockRepository, never()).update(any());
    }

    @Test
    void testDeleteProductDelegateToRepository() {
        service.deleteProduct("P001");

        verify(mockRepository, times(1)).delete("P001");
    }

    @Test
    void testGetAllProductsDelegateToRepository() {
        when(mockRepository.findAll()).thenReturn(java.util.List.of());

        service.getAllProducts();

        verify(mockRepository, times(1)).findAll();
    }

    @Test
    void testGetProductByIdDelegateToRepository() {
        Product product = buildValidProduct("P001", "Táo Mỹ");
        when(mockRepository.findById("P001")).thenReturn(Optional.of(product));

        Optional<Product> found = service.getProductById("P001");

        assertTrue(found.isPresent());
        verify(mockRepository, times(1)).findById("P001");
    }

    @Test
    void testFindProductByNameDelegateToRepository() {
        Product product = buildValidProduct("P001", "Táo Mỹ");
        when(mockRepository.findByName("Táo Mỹ")).thenReturn(Optional.of(product));

        service.findProductByName("Táo Mỹ");

        verify(mockRepository, times(1)).findByName("Táo Mỹ");
    }

    @Test
    void testFindProductByBarcodeDelegateToRepository() {
        service.findProductByBarcode("BARCODE-001");

        verify(mockRepository, times(1)).findByBarcodeCode("BARCODE-001");
    }

    @Test
    void testGetProductsByCategoryDelegateToRepository() {
        service.getProductsByCategory("Nhập khẩu");

        verify(mockRepository, times(1)).findByCategory("Nhập khẩu");
    }

    @Test
    void testValidateProductReturnsTrueForValidProduct() {
        Product product = buildValidProduct("P001", "Táo Mỹ");

        boolean valid = service.validateProduct(product);

        assertTrue(valid);
    }

    @Test
    void testValidateProductReturnsFalseForNullName() {
        Product product = new Product("P001", null, "Nhập khẩu", "SKU-001",
                                      "BARCODE-001", 15000, 25000, 20000);

        boolean valid = service.validateProduct(product);

        assertFalse(valid);
    }

    @Test
    void testValidateProductReturnsFalseForEmptyName() {
        Product product = buildValidProduct("P001", "");

        boolean valid = service.validateProduct(product);

        assertFalse(valid);
    }

    @Test
    void testValidateProductReturnsFalseForNegativeRetailPrice() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "BARCODE-001", 15000, -25000, 20000);

        boolean valid = service.validateProduct(product);

        assertFalse(valid);
    }

    @Test
    void testValidateProductReturnsFalseForNegativeWholesalePrice() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                      "BARCODE-001", 15000, 25000, -20000);

        boolean valid = service.validateProduct(product);

        assertFalse(valid);
    }

    @Test
    void testValidateProductReturnsFalseForNullSkuCode() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", null,
                                      "BARCODE-001", 15000, 25000, 20000);

        boolean valid = service.validateProduct(product);

        assertFalse(valid);
    }

    @Test
    void testValidateProductReturnsFalseForEmptySkuCode() {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "",
                                      "BARCODE-001", 15000, 25000, 20000);

        boolean valid = service.validateProduct(product);

        assertFalse(valid);
    }
}
