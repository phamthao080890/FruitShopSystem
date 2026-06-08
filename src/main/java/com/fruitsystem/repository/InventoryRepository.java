/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.repository;

import com.fruitsystem.entity.Inventory;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public class InventoryRepository implements IInventoryRepository {
    private final Map<String, Inventory> inventories = new HashMap<>();

    @Override
    public void save(Inventory entity) {
        if (entity.getInventoryId() == null || entity.getInventoryId().isEmpty()) {
            entity.setInventoryId(UUID.randomUUID().toString());
        }
        inventories.put(entity.getInventoryId(), entity);
    }

    @Override
    public Optional<Inventory> findById(String id) {
        return Optional.ofNullable(inventories.get(id));
    }

    @Override
    public List<Inventory> findAll() {
        return new ArrayList<>(inventories.values());
    }

    @Override
    public void update(Inventory entity) {
        if (inventories.containsKey(entity.getInventoryId())) {
            inventories.put(entity.getInventoryId(), entity);
        }
    }

    @Override
    public void delete(String id) {
        inventories.remove(id);
    }

    @Override
    public Optional<Inventory> findByProductId(String productId) {
        return inventories.values().stream()
                .filter(inv -> inv.getProductId().equals(productId))
                .findFirst();
    }

    @Override
    public List<Inventory> findLowStockItems() {
        return inventories.values().stream()
                .filter(Inventory::isLowStock)
                .collect(Collectors.toList());
    }

    @Override
    public List<Inventory> findItemsNeedingReorder() {
        return inventories.values().stream()
                .filter(Inventory::needsReorder)
                .collect(Collectors.toList());
    }

    @Override
    public void updateQuantity(String productId, int quantityChange) {
        findByProductId(productId).ifPresent(inv -> {
            inv.setQuantityOnHand(inv.getQuantityOnHand() + quantityChange);
            update(inv);
        });
    }
}
