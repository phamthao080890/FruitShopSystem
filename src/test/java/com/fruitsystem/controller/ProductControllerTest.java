/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.controller;

import com.fruitsystem.entity.Product;
import com.fruitsystem.service.IProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import java.util.Collections;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ProductControllerTest {

    private MockMvc mockMvc;
    private IProductService mockProductService;
    private ProductController controller;

    @BeforeEach
    void setUp() {
        mockProductService = mock(IProductService.class);

        controller = new ProductController();
        ReflectionTestUtils.setField(controller, "productService", mockProductService);

        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void testGetProductsListReturnsStatus200AndProductsList() throws Exception {
        when(mockProductService.getAllProducts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(view().name("products/list"));
    }

    @Test
    void testGetProductsListModelContainsProducts() throws Exception {
        when(mockProductService.getAllProducts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/products"))
                .andExpect(model().attributeExists("products"));
    }

    @Test
    void testGetNewProductFormReturnsStatus200AndFormView() throws Exception {
        mockMvc.perform(get("/products/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("products/form"));
    }

    @Test
    void testGetNewProductFormModelContainsIsNewTrue() throws Exception {
        mockMvc.perform(get("/products/new"))
                .andExpect(model().attribute("isNew", true));
    }

    @Test
    void testPostProductSuccessRedirectsToProductsList() throws Exception {
        mockMvc.perform(post("/products")
                .param("productId", "")
                .param("productName", "Táo Mỹ")
                .param("category", "Nhập khẩu")
                .param("skuCode", "SKU-001")
                .param("barcodeCode", "APPLE-001")
                .param("importPrice", "15000")
                .param("retailPrice", "25000")
                .param("wholesalePrice", "20000"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/products"));
    }

    @Test
    void testGetEditProductFoundReturnsStatus200AndFormView() throws Exception {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                       "APPLE-001", 15000, 25000, 20000);
        when(mockProductService.getProductById("P001")).thenReturn(Optional.of(product));

        mockMvc.perform(get("/products/P001/edit"))
                .andExpect(status().isOk())
                .andExpect(view().name("products/form"));
    }

    @Test
    void testGetEditProductFoundModelContainsIsNewFalse() throws Exception {
        Product product = new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                                       "APPLE-001", 15000, 25000, 20000);
        when(mockProductService.getProductById("P001")).thenReturn(Optional.of(product));

        mockMvc.perform(get("/products/P001/edit"))
                .andExpect(model().attribute("isNew", false));
    }

    @Test
    void testGetEditProductNotFoundRedirectsToProductsList() throws Exception {
        when(mockProductService.getProductById("NONEXISTENT")).thenReturn(Optional.empty());

        mockMvc.perform(get("/products/NONEXISTENT/edit"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/products"));
    }

    @Test
    void testPostUpdateProductSuccessRedirectsToProductsList() throws Exception {
        mockMvc.perform(post("/products/P001")
                .param("productId", "P001")
                .param("productName", "Táo Mỹ Updated")
                .param("category", "Nhập khẩu")
                .param("skuCode", "SKU-001")
                .param("barcodeCode", "APPLE-001")
                .param("importPrice", "15000")
                .param("retailPrice", "25000")
                .param("wholesalePrice", "20000"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/products"));
    }

    @Test
    void testPostDeleteProductSuccessRedirectsToProductsList() throws Exception {
        when(mockProductService.getProductById("P001")).thenReturn(Optional.of(
                new Product("P001", "Táo Mỹ", "Nhập khẩu", "SKU-001",
                           "APPLE-001", 15000, 25000, 20000)));

        mockMvc.perform(post("/products/P001/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/products"));
    }

    @Test
    void testPostDeleteProductNotFoundRedirectsToProductsList() throws Exception {
        when(mockProductService.getProductById("NONEXISTENT")).thenReturn(Optional.empty());

        mockMvc.perform(post("/products/NONEXISTENT/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/products"));
    }
}
