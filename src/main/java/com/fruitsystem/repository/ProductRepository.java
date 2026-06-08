/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.repository;

import com.fruitsystem.entity.Product;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public class ProductRepository implements IProductRepository {
    private final Map<String, Product> products = new HashMap<>();

    @Override
    public void save(Product entity) {
        if (entity.getProductId() == null || entity.getProductId().isEmpty()) {
            entity.setProductId(UUID.randomUUID().toString());
        }
        products.put(entity.getProductId(), entity);
    }

    @Override
    public Optional<Product> findById(String id) {
        return Optional.ofNullable(products.get(id));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    @Override
    public void update(Product entity) {
        if (products.containsKey(entity.getProductId())) {
            products.put(entity.getProductId(), entity);
        }
    }

    @Override
    public void delete(String id) {
        products.remove(id);
    }

    @Override
    public Optional<Product> findByName(String productName) {
        return products.values().stream()
                .filter(p -> p.getProductName().equalsIgnoreCase(productName))
                .findFirst();
    }

    @Override
    public Optional<Product> findBySkuCode(String skuCode) {
        return products.values().stream()
                .filter(p -> p.getSkuCode().equals(skuCode))
                .findFirst();
    }

    @Override
    public Optional<Product> findByBarcodeCode(String barcodeCode) {
        return products.values().stream()
                .filter(p -> p.getBarcodeCode().equals(barcodeCode))
                .findFirst();
    }

    @Override
    public List<Product> findByCategory(String category) {
        return products.values().stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }
}
