/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.controller;

import com.fruitsystem.service.IInventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// Displays inventory status and alerts for stock management
@Controller
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private IInventoryService inventoryService;

    // Show two sections: items needing reorder and low stock alerts
    @GetMapping
    public String list(Model model) {
        model.addAttribute("inventories", inventoryService.getReorderRequiredItems());
        model.addAttribute("lowStockAlerts", inventoryService.getLowStockAlerts());
        return "inventory/list";
    }
}
