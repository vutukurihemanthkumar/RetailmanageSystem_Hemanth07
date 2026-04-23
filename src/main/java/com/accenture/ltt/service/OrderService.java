package com.accenture.ltt.service;

import java.util.List;
import com.accenture.ltt.bean.OrderBean;

public interface OrderService {

    List<OrderBean> getOrderDetailsByCustomerId(int customerId);

    List<OrderBean> getOrderDetailsByCustomerTypeAndBillInRange(
        String customerType, double minimum, double maximum
    );
}