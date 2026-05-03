package com.BookStoreApp.api.service.impl;

import com.BookStoreApp.api.repository.CustomerRepository;
import com.BookStoreApp.api.model.Customer;
import com.BookStoreApp.api.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> readAllCustomer() {
        return customerRepository.findAll();
    }

    @Override
    public Customer readCustomer(long customerId) {
        return customerRepository.findById(customerId).orElse(null);
    }

    @Override
    public Customer updateCustomer(long customerId, Customer customer) {
        Customer customer1 = customerRepository.findById(customerId).orElse(null);
        customer1.setCustomerName(customer.getCustomerName());
        customer1.setCustomerEmail(customer.getCustomerEmail());
        return customerRepository.save(customer1);
    }

    @Override
    public String deleteCustomer(long customerId) {
        customerRepository.deleteById(customerId);
        return "Customer removed successfully";
    }
}
