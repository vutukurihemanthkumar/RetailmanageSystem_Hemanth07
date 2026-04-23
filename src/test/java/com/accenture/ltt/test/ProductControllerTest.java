package com.accenture.ltt.test;

import com.accenture.ltt.bean.ProductBean;
import com.accenture.ltt.service.ProductService;
import com.accenture.ltt.web.controller.ProductController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    // Test - PUT update product stock (success)
    @Test
    public void testUpdateProductStock_Success() throws Exception {
        when(productService.updateProductStock(any(ProductBean.class)))
                .thenReturn(50);

        String productJson = "{\"productId\":1,\"productStock\":50}";

        mockMvc.perform(put("/product/controller/updateProductStock")
               .contentType(MediaType.APPLICATION_JSON)
               .content(productJson))
               .andExpect(status().isOk());

        verify(productService, times(1)).updateProductStock(any(ProductBean.class));
    }

    // Test - PUT update product stock (returns null - internal server error)
    @Test
    public void testUpdateProductStock_Failure() throws Exception {
        when(productService.updateProductStock(any(ProductBean.class)))
                .thenReturn(null);

        String productJson = "{\"productId\":99,\"productStock\":50}";

        mockMvc.perform(put("/product/controller/updateProductStock")
               .contentType(MediaType.APPLICATION_JSON)
               .content(productJson))
               .andExpect(status().isInternalServerError());

        verify(productService, times(1)).updateProductStock(any(ProductBean.class));
    }

    // Test - PUT update product stock (zero stock)
    @Test
    public void testUpdateProductStock_ZeroStock() throws Exception {
        when(productService.updateProductStock(any(ProductBean.class)))
                .thenReturn(0);

        String productJson = "{\"productId\":1,\"productStock\":0}";

        mockMvc.perform(put("/product/controller/updateProductStock")
               .contentType(MediaType.APPLICATION_JSON)
               .content(productJson))
               .andExpect(status().isOk());

        verify(productService, times(1)).updateProductStock(any(ProductBean.class));
    }
}