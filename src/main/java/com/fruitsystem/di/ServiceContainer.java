/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.di;

import com.fruitsystem.repository.*;
import com.fruitsystem.service.*;

/**
 * Simple Dependency Injection Container (Service Locator Pattern)
 * Manages object creation and lifetime (Transient, Scoped, Singleton)
 *
 * SERVICE LIFETIMES EXPLANATION:
 * =============================
 * 1. SINGLETON: One instance shared throughout the application lifetime
 *    - Used for: Repositories (stateless data access)
 *    - Why: Repositories are thread-safe and stateless, safe to share
 *    - Example: ProductRepository instance shared by all ProductServices
 *
 * 2. SCOPED: One instance per business transaction/request
 *    - Used for: Business Services (ProductService, InventoryService)
 *    - Why: Services hold transaction context and business logic state
 *    - Example: A fresh ProductService for each order processing
 *
 * 3. TRANSIENT: New instance created each time it's requested
 *    - Used for: ShoppingCartService
 *    - Why: Cart is session/transaction specific, each user needs isolated cart
 *    - Example: Each POS user gets their own cart instance
 */
public class ServiceContainer {
    private static ServiceContainer instance;

    // Singleton repositories (created once and reused)
    private IProductRepository productRepository;
    private IInventoryRepository inventoryRepository;

    // Service factory caches for scoped/transient
    private IProductService scopedProductService;
    private IInventoryService scopedInventoryService;

    private ServiceContainer() {
        // Private constructor for singleton pattern
        initializeSingletonRepositories();
    }

    /**
     * Get the single instance of ServiceContainer
     */
    public static ServiceContainer getInstance() {
        if (instance == null) {
            instance = new ServiceContainer();
        }
        return instance;
    }

    /**
     * Initialize singleton repositories
     */
    private void initializeSingletonRepositories() {
        // Repositories are created once and reused (Singleton lifetime)
        this.productRepository = new ProductRepository();
        this.inventoryRepository = new InventoryRepository();
    }

    /**
     * Get ProductService (Scoped lifetime - one per transaction)
     * Creates new instance with injected dependencies
     */
    public IProductService getProductService() {
        // For demonstration, returning new instance (true scoped behavior)
        return new ProductService(productRepository);
    }

    /**
     * Get InventoryService (Scoped lifetime - one per transaction)
     * Creates new instance with injected dependencies
     */
    public IInventoryService getInventoryService() {
        // For demonstration, returning new instance (true scoped behavior)
        return new InventoryService(inventoryRepository);
    }

    /**
     * Get ShoppingCartService (Transient lifetime - one per request/session)
     * Always creates a new instance for session isolation
     */
    public IShoppingCartService getShoppingCartService() {
        // Transient: Always create new instance
        IProductService productService = getProductService();
        IInventoryService inventoryService = getInventoryService();
        return new ShoppingCartService(productService, inventoryService);
    }

    /**
     * Get Singleton ProductRepository
     */
    public IProductRepository getProductRepository() {
        return productRepository;
    }

    /**
     * Get Singleton InventoryRepository
     */
    public IInventoryRepository getInventoryRepository() {
        return inventoryRepository;
    }
}
