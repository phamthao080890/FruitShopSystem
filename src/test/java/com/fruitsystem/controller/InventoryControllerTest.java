/**
 * Author: Pham Thi Ngoc Thao
 * MSSV: K24DTCN256
 */
package com.fruitsystem.controller;

import com.fruitsystem.service.IInventoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import java.util.Collections;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class InventoryControllerTest {

    private MockMvc mockMvc;
    private IInventoryService mockInventoryService;
    private InventoryController controller;

    @BeforeEach
    void setUp() {
        mockInventoryService = mock(IInventoryService.class);

        controller = new InventoryController();
        ReflectionTestUtils.setField(controller, "inventoryService", mockInventoryService);

        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void testGetInventoryListReturnsStatus200AndInventoryListView() throws Exception {
        when(mockInventoryService.getReorderRequiredItems()).thenReturn(Collections.emptyList());
        when(mockInventoryService.getLowStockAlerts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/inventory"))
                .andExpect(status().isOk())
                .andExpect(view().name("inventory/list"));
    }

    @Test
    void testGetInventoryListModelContainsInventories() throws Exception {
        when(mockInventoryService.getReorderRequiredItems()).thenReturn(Collections.emptyList());
        when(mockInventoryService.getLowStockAlerts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/inventory"))
                .andExpect(model().attributeExists("inventories"));
    }

    @Test
    void testGetInventoryListModelContainsLowStockAlerts() throws Exception {
        when(mockInventoryService.getReorderRequiredItems()).thenReturn(Collections.emptyList());
        when(mockInventoryService.getLowStockAlerts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/inventory"))
                .andExpect(model().attributeExists("lowStockAlerts"));
    }
}
