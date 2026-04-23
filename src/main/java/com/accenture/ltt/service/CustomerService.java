package com.accenture.ltt.service;

import java.util.List;

import com.accenture.ltt.bean.CustomerBean;

public interface CustomerService {

    CustomerBean updateCustomerType(CustomerBean customerBean);

    List<CustomerBean> getCustomerDetailsByType(String customerType);
}