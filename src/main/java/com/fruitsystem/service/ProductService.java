/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.service;

import com.fruitsystem.entity.Product;
import com.fruitsystem.repository.IProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.Optional;

// Handles product business logic: validation, creation, updates, and deletion
@Service
public class ProductService implements IProductService {
    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

    @Autowired
    private IProductRepository productRepository;

    public ProductService() {
    }

    // Constructor injection for testing
    public ProductService(IProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void createProduct(Product product) {
        if (!validateProduct(product)) {
            throw new IllegalArgumentException("Invalid product data");
        }
        productRepository.save(product);
        logger.info("Product created: {}", product.getProductName());
    }

    @Override
    public Optional<Product> getProductById(String productId) {
        return productRepository.findById(productId);
    }

    @Override
    public Optional<Product> findProductByName(String productName) {
        return productRepository.findByName(productName);
    }

    @Override
    public Optional<Product> findProductByBarcode(String barcodeCode) {
        return productRepository.findByBarcodeCode(barcodeCode);
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public void updateProduct(Product product) {
        if (!validateProduct(product)) {
            throw new IllegalArgumentException("Invalid product data");
        }
        productRepository.update(product);
        logger.info("Product updated: {}", product.getProductName());
    }

    @Override
    public void deleteProduct(String productId) {
        productRepository.delete(productId);
        logger.info("Product deleted with ID: {}", productId);
    }

    @Override
    public boolean validateProduct(Product product) {
        // Validate product has required fields
        if (product.getProductName() == null || product.getProductName().isEmpty()) {
            return false;
        }
        if (product.getRetailPrice() <= 0 || product.getWholesalePrice() <= 0) {
            return false;
        }
        if (product.getSkuCode() == null || product.getSkuCode().isEmpty()) {
            return false;
        }
        return true;
    }
}
