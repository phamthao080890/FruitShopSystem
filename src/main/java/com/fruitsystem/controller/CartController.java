/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.controller;

import com.fruitsystem.service.IInventoryService;
import com.fruitsystem.service.IShoppingCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Manages shopping cart operations: view, add, remove, and checkout
// Cart is session-scoped (one cart per HTTP session)
@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private IShoppingCartService cartService;

    @Autowired
    private IInventoryService inventoryService;

    // Display current cart contents
    @GetMapping
    public String view(Model model) {
        model.addAttribute("cartItems", cartService.getCartItems());
        model.addAttribute("total", cartService.getCartTotal());
        return "cart/view";
    }

    // Add item to cart (receives product ID and current price from product card)
    @PostMapping("/add")
    public String add(
            @RequestParam String productId,
            @RequestParam int quantity,
            @RequestParam double price,
            RedirectAttributes redirectAttributes) {
        try {
            cartService.addToCart(productId, quantity, price);
            redirectAttributes.addFlashAttribute("message", "Item added to cart");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error: " + e.getMessage());
        }
        return "redirect:/cart";
    }

    // Remove item from cart by product ID
    @PostMapping("/remove/{productId}")
    public String remove(@PathVariable String productId, RedirectAttributes redirectAttributes) {
        cartService.removeFromCart(productId);
        redirectAttributes.addFlashAttribute("message", "Item removed from cart");
        return "redirect:/cart";
    }

    // Complete checkout: deduct stock for all items, then clear cart
    @PostMapping("/checkout")
    public String checkout(RedirectAttributes redirectAttributes) {
        try {
            var cartItems = cartService.getCartItems();
            // Deduct each item from inventory
            for (var item : cartItems) {
                inventoryService.deductStock(item.getProductId(), item.getQuantity());
            }
            cartService.clearCart();
            redirectAttributes.addFlashAttribute("message", "Checkout successful!");
            return "redirect:/";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Checkout failed: " + e.getMessage());
            return "redirect:/cart";
        }
    }
}
