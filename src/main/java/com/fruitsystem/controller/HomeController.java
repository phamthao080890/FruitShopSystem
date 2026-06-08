/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.controller;

import com.fruitsystem.service.IInventoryService;
import com.fruitsystem.service.IProductService;
import com.fruitsystem.service.IShoppingCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// Displays dashboard with system overview statistics
@Controller
public class HomeController {

    @Autowired
    private IProductService productService;

    @Autowired
    private IInventoryService inventoryService;

    @Autowired
    private IShoppingCartService cartService;

    // Dashboard home page with quick stats and alerts
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("productCount", productService.getAllProducts().size());
        model.addAttribute("cartCount", cartService.getCartItemCount());
        model.addAttribute("cartTotal", cartService.getCartTotal());
        model.addAttribute("lowStockAlerts", inventoryService.getLowStockAlerts());

        return "index";
    }
}
