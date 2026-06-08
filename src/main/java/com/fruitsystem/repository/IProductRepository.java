/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.repository;

import com.fruitsystem.entity.Product;
import java.util.List;
import java.util.Optional;

/**
 * Product-specific repository interface
 */
public interface IProductRepository extends IRepository<Product, String> {
    Optional<Product> findByName(String productName);
    Optional<Product> findBySkuCode(String skuCode);
    Optional<Product> findByBarcodeCode(String barcodeCode);
    List<Product> findByCategory(String category);
}
