/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.service;

import com.fruitsystem.entity.Product;
import java.util.List;
import java.util.Optional;

/**
 * Product Service interface - defines business logic for product management
 */
public interface IProductService {
    void createProduct(Product product);
    Optional<Product> getProductById(String productId);
    Optional<Product> findProductByName(String productName);
    Optional<Product> findProductByBarcode(String barcodeCode);
    List<Product> getProductsByCategory(String category);
    List<Product> getAllProducts();
    void updateProduct(Product product);
    void deleteProduct(String productId);
    boolean validateProduct(Product product);
}
