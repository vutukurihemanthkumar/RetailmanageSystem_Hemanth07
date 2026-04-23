package com.accenture.ltt.test;

import com.accenture.ltt.bean.CustomerBean;
import com.accenture.ltt.service.CustomerService;
import com.accenture.ltt.web.controller.CustomerController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Arrays;
import java.util.Collections;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CustomerController.class)
@EnableAutoConfiguration(exclude = {
    DataSourceAutoConfiguration.class,
    DataSourceTransactionManagerAutoConfiguration.class,
    HibernateJpaAutoConfiguration.class
})
public class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CustomerService customerService;

    // Test - GET customers by type (found)
    @Test
    public void testGetCustomerDetailsByType_Found() throws Exception {
        CustomerBean c1 = new CustomerBean();
        c1.setCustomerId(1);
        c1.setCustomerType("PREMIUM");

        CustomerBean c2 = new CustomerBean();
        c2.setCustomerId(2);
        c2.setCustomerType("PREMIUM");

        when(customerService.getCustomerDetailsByType("PREMIUM"))
                .thenReturn(Arrays.asList(c1, c2));

        mockMvc.perform(get("/customer/controller/getCustomersByType/PREMIUM"))
               .andExpect(status().isOk());

        verify(customerService, times(1)).getCustomerDetailsByType("PREMIUM");
    }

    // Test - GET customers by type (null - not found)
    @Test
    public void testGetCustomerDetailsByType_NotFound() throws Exception {
        when(customerService.getCustomerDetailsByType("PREMIUM"))
                .thenReturn(null);

        mockMvc.perform(get("/customer/controller/getCustomersByType/PREMIUM"))
               .andExpect(status().isNotFound());

        verify(customerService, times(1)).getCustomerDetailsByType("PREMIUM");
    }

    // Test - GET customers by type (empty list)
    @Test
    public void testGetCustomerDetailsByType_EmptyList() throws Exception {
        when(customerService.getCustomerDetailsByType("REGULAR"))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/customer/controller/getCustomersByType/REGULAR"))
               .andExpect(status().isOk());

        verify(customerService, times(1)).getCustomerDetailsByType("REGULAR");
    }

    // Test - PUT update customer type (success)
    @Test
    public void testUpdateCustomerType_Success() throws Exception {
        CustomerBean updated = new CustomerBean();
        updated.setCustomerId(1);
        updated.setCustomerType("PREMIUM");
        updated.setCustomerEmail("john@test.com");

        when(customerService.updateCustomerType(any(CustomerBean.class)))
                .thenReturn(updated);

        String customerJson = "{\"customerId\":1,\"customerType\":\"PREMIUM\",\"customerEmail\":\"john@test.com\"}";

        mockMvc.perform(put("/customer/controller/updateCustomer")
               .contentType(MediaType.APPLICATION_JSON)
               .content(customerJson))
               .andExpect(status().isOk());

        verify(customerService, times(1)).updateCustomerType(any(CustomerBean.class));
    }

    // Test - PUT update customer type (null - internal server error)
    @Test
    public void testUpdateCustomerType_Failure() throws Exception {
        when(customerService.updateCustomerType(any(CustomerBean.class)))
                .thenReturn(null);

        String customerJson = "{\"customerId\":99,\"customerType\":\"PREMIUM\",\"customerEmail\":\"unknown@test.com\"}";

        mockMvc.perform(put("/customer/controller/updateCustomer")
               .contentType(MediaType.APPLICATION_JSON)
               .content(customerJson))
               .andExpect(status().isInternalServerError());

        verify(customerService, times(1)).updateCustomerType(any(CustomerBean.class));
    }
}