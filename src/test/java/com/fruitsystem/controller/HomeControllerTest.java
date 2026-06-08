/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.controller;

import com.fruitsystem.service.IInventoryService;
import com.fruitsystem.service.IProductService;
import com.fruitsystem.service.IShoppingCartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import java.util.Collections;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class HomeControllerTest {

    private MockMvc mockMvc;
    private IProductService mockProductService;
    private IShoppingCartService mockCartService;
    private IInventoryService mockInventoryService;
    private HomeController controller;

    @BeforeEach
    void setUp() {
        mockProductService = mock(IProductService.class);
        mockCartService = mock(IShoppingCartService.class);
        mockInventoryService = mock(IInventoryService.class);

        controller = new HomeController();
        ReflectionTestUtils.setField(controller, "productService", mockProductService);
        ReflectionTestUtils.setField(controller, "cartService", mockCartService);
        ReflectionTestUtils.setField(controller, "inventoryService", mockInventoryService);

        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void testGetHomeReturnsStatus200AndIndexView() throws Exception {
        when(mockProductService.getAllProducts()).thenReturn(Collections.emptyList());
        when(mockCartService.getCartItemCount()).thenReturn(0);
        when(mockCartService.getCartTotal()).thenReturn(0.0);
        when(mockInventoryService.getLowStockAlerts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"));
    }

    @Test
    void testGetHomeModelContainsProductCount() throws Exception {
        when(mockProductService.getAllProducts()).thenReturn(Collections.emptyList());
        when(mockCartService.getCartItemCount()).thenReturn(0);
        when(mockCartService.getCartTotal()).thenReturn(0.0);
        when(mockInventoryService.getLowStockAlerts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/"))
                .andExpect(model().attributeExists("productCount"));
    }

    @Test
    void testGetHomeModelContainsCartCount() throws Exception {
        when(mockProductService.getAllProducts()).thenReturn(Collections.emptyList());
        when(mockCartService.getCartItemCount()).thenReturn(0);
        when(mockCartService.getCartTotal()).thenReturn(0.0);
        when(mockInventoryService.getLowStockAlerts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/"))
                .andExpect(model().attributeExists("cartCount"));
    }

    @Test
    void testGetHomeModelContainsCartTotal() throws Exception {
        when(mockProductService.getAllProducts()).thenReturn(Collections.emptyList());
        when(mockCartService.getCartItemCount()).thenReturn(0);
        when(mockCartService.getCartTotal()).thenReturn(0.0);
        when(mockInventoryService.getLowStockAlerts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/"))
                .andExpect(model().attributeExists("cartTotal"));
    }

    @Test
    void testGetHomeModelContainsLowStockAlerts() throws Exception {
        when(mockProductService.getAllProducts()).thenReturn(Collections.emptyList());
        when(mockCartService.getCartItemCount()).thenReturn(0);
        when(mockCartService.getCartTotal()).thenReturn(0.0);
        when(mockInventoryService.getLowStockAlerts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/"))
                .andExpect(model().attributeExists("lowStockAlerts"));
    }
}
