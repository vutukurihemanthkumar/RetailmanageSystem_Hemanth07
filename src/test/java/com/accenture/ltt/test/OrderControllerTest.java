package com.accenture.ltt.test;

import com.accenture.ltt.bean.OrderBean;
import com.accenture.ltt.service.OrderService;
import com.accenture.ltt.web.controller.OrderController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Arrays;
import java.util.Collections;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;

    // Test - GET orders by customer ID (found)
    @Test
    public void testGetOrderDetailsByCustomerId_Found() throws Exception {
        OrderBean o1 = new OrderBean();
        o1.setOrderId(1);
        o1.setCustomerId(101);

        OrderBean o2 = new OrderBean();
        o2.setOrderId(2);
        o2.setCustomerId(101);

        when(orderService.getOrderDetailsByCustomerId(101))
                .thenReturn(Arrays.asList(o1, o2));

        mockMvc.perform(get("/order/controller/getOrderDetailsByCustomerId/101"))
               .andExpect(status().isOk());

        verify(orderService, times(1)).getOrderDetailsByCustomerId(101);
    }

    // Test - GET orders by customer ID (returns null - not found)
    @Test
    public void testGetOrderDetailsByCustomerId_NotFound() throws Exception {
        when(orderService.getOrderDetailsByCustomerId(999))
                .thenReturn(null);

        mockMvc.perform(get("/order/controller/getOrderDetailsByCustomerId/999"))
               .andExpect(status().isNotFound());

        verify(orderService, times(1)).getOrderDetailsByCustomerId(999);
    }

    // Test - GET orders by customer ID (empty list)
    @Test
    public void testGetOrderDetailsByCustomerId_EmptyList() throws Exception {
        when(orderService.getOrderDetailsByCustomerId(101))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/order/controller/getOrderDetailsByCustomerId/101"))
               .andExpect(status().isOk());

        verify(orderService, times(1)).getOrderDetailsByCustomerId(101);
    }

    // Test - GET orders by customer type and bill range (found)
    @Test
    public void testGetOrdersByTypeAndBillRange_Found() throws Exception {
        OrderBean o1 = new OrderBean();
        o1.setOrderId(1);
        o1.setBillingAmount(1500.0);

        OrderBean o2 = new OrderBean();
        o2.setOrderId(2);
        o2.setBillingAmount(2500.0);

        when(orderService.getOrderDetailsByCustomerTypeAndBillInRange("PREMIUM", 1000.0, 3000.0))
                .thenReturn(Arrays.asList(o1, o2));

        mockMvc.perform(get("/order/controller/getOrderDetailsByCustomerTypeAndBillInRange/PREMIUM--1000.0--3000.0"))
               .andExpect(status().isOk());

        verify(orderService, times(1))
                .getOrderDetailsByCustomerTypeAndBillInRange("PREMIUM", 1000.0, 3000.0);
    }

    // Test - GET orders by customer type and bill range (returns null - not found)
    @Test
    public void testGetOrdersByTypeAndBillRange_NotFound() throws Exception {
        when(orderService.getOrderDetailsByCustomerTypeAndBillInRange("PREMIUM", 1000.0, 3000.0))
                .thenReturn(null);

        mockMvc.perform(get("/order/controller/getOrderDetailsByCustomerTypeAndBillInRange/PREMIUM--1000.0--3000.0"))
               .andExpect(status().isNotFound());

        verify(orderService, times(1))
                .getOrderDetailsByCustomerTypeAndBillInRange("PREMIUM", 1000.0, 3000.0);
    }

    // Test - GET orders by customer type and bill range (empty list)
    @Test
    public void testGetOrdersByTypeAndBillRange_EmptyList() throws Exception {
        when(orderService.getOrderDetailsByCustomerTypeAndBillInRange("REGULAR", 500.0, 2000.0))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/order/controller/getOrderDetailsByCustomerTypeAndBillInRange/REGULAR--500.0--2000.0"))
               .andExpect(status().isOk());

        verify(orderService, times(1))
                .getOrderDetailsByCustomerTypeAndBillInRange("REGULAR", 500.0, 2000.0);
    }
}