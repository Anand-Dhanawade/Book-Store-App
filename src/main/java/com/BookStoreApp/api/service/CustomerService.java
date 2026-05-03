package com.BookStoreApp.api.service;

import com.BookStoreApp.api.model.Customer;

import java.util.List;

public interface CustomerService {
    Customer createCustomer(Customer customer);

    List<Customer> readAllCustomer();

    Customer readCustomer(long customerId);

    Customer updateCustomer(long customerId, Customer customer);

    String deleteCustomer(long customerId);
}
