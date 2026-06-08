/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem;

import com.fruitsystem.entity.Inventory;
import com.fruitsystem.entity.Product;
import com.fruitsystem.service.IInventoryService;
import com.fruitsystem.service.IProductService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

// Spring Boot entry point for the Fruit Shop System
@SpringBootApplication
public class FruitShopApplication {

    public static void main(String[] args) {
        SpringApplication.run(FruitShopApplication.class, args);
    }

    // Initialize sample data on application startup
    @Bean
    public CommandLineRunner initializeData(IProductService productService, IInventoryService inventoryService) {
        return args -> {
            // Sample product 1: Apple - Táo Mỹ
            // Prices: Import (15k) → Retail (25k), Wholesale (20k)
            Product product1 = new Product(
                "P001", "Táo Mỹ", "Trái cây nhập khẩu",
                "SKU001", "BC001", 15000, 25000, 20000,
                "https://leonsfruitshop.co.uk/wp-content/uploads/2025/06/redel.jpg"
            );
            product1.setDescription("Táo Mỹ tươi ngon, giàu vitamin C và chất xơ. Rất tốt cho sức khỏe.");

            // Sample product 2: Orange - Cam Valencia
            Product product2 = new Product(
                "P002", "Cam Valencia", "Trái cây nhập khẩu",
                "SKU002", "BC002", 12000, 20000, 18000,
                "data:image/jpeg;base64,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"
            );
            product2.setDescription("Cam Valencia ngon, nước sữa, màu sắc vàng óng ánh. Giàu vitamin C.");

            // Banana - Chuối Ấn Độ
            Product product3 = new Product(
                "P003", "Chuối Ấn Độ", "Trái cây nhập khẩu",
                "SKU003", "BC003", 8000, 15000, 12000,
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS_a6eYBqYJbm58RcYn_bxMCc3Zf30NmRmE3g&s"
            );
            product3.setDescription("Chuối Ấn Độ chín vàng, ăn rất ngon, giàu kali và năng lượng.");

            // Create all products
            productService.createProduct(product1);
            productService.createProduct(product2);
            productService.createProduct(product3);

            // Initialize inventory for each product
            // Format: (id, productId, quantity, minimumLevel, reorderPoint)
            Inventory inv1 = new Inventory("INV001", "P001", 100, 20, 10);
            Inventory inv2 = new Inventory("INV002", "P002", 50, 15, 5);
            Inventory inv3 = new Inventory("INV003", "P003", 25, 10, 5);

            inventoryService.createInventory(inv1);
            inventoryService.createInventory(inv2);
            inventoryService.createInventory(inv3);
        };
    }
}
