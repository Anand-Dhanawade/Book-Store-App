package com.BookStoreApp.api.controller;

import com.BookStoreApp.api.model.Customer;
import com.BookStoreApp.api.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer){
        return customerService.createCustomer(customer);
    }

    @GetMapping
    public List<Customer> readAllCustomer(){
        return customerService.readAllCustomer();
    }

    @GetMapping("/{customerId}")
    public Customer readCustomer(@PathVariable long customerId){
        return customerService.readCustomer(customerId);
    }
    @PutMapping("/update/{customerId}")
    public Customer updateCustomer(@PathVariable long customerId,@RequestBody Customer customer){
        return customerService.updateCustomer(customerId,customer);
    }
    @DeleteMapping("/delete/{customerId}")
    public String deleteCustomer(@PathVariable long customerId){
        return customerService.deleteCustomer(customerId);
    }

}
