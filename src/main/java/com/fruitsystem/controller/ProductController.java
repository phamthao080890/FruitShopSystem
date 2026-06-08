/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.controller;

import com.fruitsystem.entity.Product;
import com.fruitsystem.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Optional;

// Handles HTTP requests for product CRUD and form rendering
@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private IProductService productService;

    // Display all products
    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "products/list";
    }

    // Show blank form for creating new product
    @GetMapping("/new")
    public String newProductForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("isNew", true);
        return "products/form";
    }

    // Process new product submission
    @PostMapping
    public String create(
            @RequestParam String productName,
            @RequestParam String category,
            @RequestParam String skuCode,
            @RequestParam String barcodeCode,
            @RequestParam double importPrice,
            @RequestParam double retailPrice,
            @RequestParam double wholesalePrice,
            @RequestParam(required = false) String imageUrl,
            @RequestParam(required = false) String description,
            RedirectAttributes redirectAttributes) {
        try {
            Product product = new Product(null, productName, category, skuCode, barcodeCode,
                    importPrice, retailPrice, wholesalePrice, imageUrl);
            if (description != null && !description.isEmpty()) {
                product.setDescription(description);
            }
            productService.createProduct(product);
            redirectAttributes.addFlashAttribute("message", "Product created successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error creating product: " + e.getMessage());
        }
        return "redirect:/products";
    }

    // Show form pre-filled with existing product data
    @GetMapping("/{id}/edit")
    public String editProductForm(@PathVariable String id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Product> product = productService.getProductById(id);
        if (product.isPresent()) {
            model.addAttribute("product", product.get());
            model.addAttribute("isNew", false);
            return "products/form";
        } else {
            redirectAttributes.addFlashAttribute("error", "Product not found");
            return "redirect:/products";
        }
    }

    // Process product update with all editable fields
    @PostMapping("/{id}")
    public String update(
            @PathVariable String id,
            @RequestParam String productName,
            @RequestParam String category,
            @RequestParam String skuCode,
            @RequestParam String barcodeCode,
            @RequestParam double importPrice,
            @RequestParam double retailPrice,
            @RequestParam double wholesalePrice,
            @RequestParam(required = false) String imageUrl,
            @RequestParam(required = false) String description,
            RedirectAttributes redirectAttributes) {
        try {
            Optional<Product> existingProduct = productService.getProductById(id);
            if (existingProduct.isPresent()) {
                Product product = existingProduct.get();
                product.setProductName(productName);
                product.setCategory(category);
                product.setSkuCode(skuCode);
                product.setBarcodeCode(barcodeCode);
                product.setImportPrice(importPrice);
                product.setRetailPrice(retailPrice);
                product.setWholesalePrice(wholesalePrice);
                product.setImageUrl(imageUrl);
                if (description != null && !description.isEmpty()) {
                    product.setDescription(description);
                }
                productService.updateProduct(product);
                redirectAttributes.addFlashAttribute("message", "Product updated successfully");
            } else {
                redirectAttributes.addFlashAttribute("error", "Product not found");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error updating product: " + e.getMessage());
        }
        return "redirect:/products";
    }

    // Delete product and redirect with confirmation message
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            Optional<Product> product = productService.getProductById(id);
            if (product.isPresent()) {
                productService.deleteProduct(id);
                redirectAttributes.addFlashAttribute("message", "Product deleted successfully");
            } else {
                redirectAttributes.addFlashAttribute("error", "Product not found");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting product: " + e.getMessage());
        }
        return "redirect:/products";
    }
}
