/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.controller;

import com.fruitsystem.entity.CartItem;
import com.fruitsystem.service.IInventoryService;
import com.fruitsystem.service.IShoppingCartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import java.util.Collections;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class CartControllerTest {

    private MockMvc mockMvc;
    private IShoppingCartService mockCartService;
    private IInventoryService mockInventoryService;
    private CartController controller;

    @BeforeEach
    void setUp() {
        mockCartService = mock(IShoppingCartService.class);
        mockInventoryService = mock(IInventoryService.class);

        controller = new CartController();
        ReflectionTestUtils.setField(controller, "cartService", mockCartService);
        ReflectionTestUtils.setField(controller, "inventoryService", mockInventoryService);

        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void testGetCartViewReturnsStatus200AndCartView() throws Exception {
        when(mockCartService.getCartItems()).thenReturn(Collections.emptyList());
        when(mockCartService.getCartTotal()).thenReturn(0.0);

        mockMvc.perform(get("/cart"))
                .andExpect(status().isOk())
                .andExpect(view().name("cart/view"));
    }

    @Test
    void testGetCartViewModelContainsCartItems() throws Exception {
        when(mockCartService.getCartItems()).thenReturn(Collections.emptyList());
        when(mockCartService.getCartTotal()).thenReturn(0.0);

        mockMvc.perform(get("/cart"))
                .andExpect(model().attributeExists("cartItems"));
    }

    @Test
    void testGetCartViewModelContainsTotal() throws Exception {
        when(mockCartService.getCartItems()).thenReturn(Collections.emptyList());
        when(mockCartService.getCartTotal()).thenReturn(0.0);

        mockMvc.perform(get("/cart"))
                .andExpect(model().attributeExists("total"));
    }

    @Test
    void testPostAddToCartSuccessRedirectsToCart() throws Exception {
        mockMvc.perform(post("/cart/add")
                .param("productId", "P001")
                .param("quantity", "5")
                .param("price", "25000"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cart"));
    }

    @Test
    void testPostAddToCartServiceThrowsRedirectsToCart() throws Exception {
        doThrow(new IllegalStateException("Insufficient stock"))
                .when(mockCartService).addToCart("P001", 100, 25000);

        mockMvc.perform(post("/cart/add")
                .param("productId", "P001")
                .param("quantity", "100")
                .param("price", "25000"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cart"));
    }

    @Test
    void testPostRemoveFromCartRedirectsToCart() throws Exception {
        mockMvc.perform(post("/cart/remove/P001"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cart"));
    }

    @Test
    void testPostCheckoutSuccessRedirectsToHome() throws Exception {
        when(mockCartService.getCartItems()).thenReturn(Collections.emptyList());

        mockMvc.perform(post("/cart/checkout"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));
    }

    @Test
    void testPostCheckoutDeductStockThrowsRedirectsToCart() throws Exception {
        CartItem item = new CartItem("CI001", "P001", "Táo Mỹ", 5, 25000);
        when(mockCartService.getCartItems()).thenReturn(java.util.List.of(item));
        doThrow(new IllegalStateException("Insufficient stock"))
                .when(mockInventoryService).deductStock("P001", 5);

        mockMvc.perform(post("/cart/checkout"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cart"));
    }
}
