package com.BookStoreApp.api.repository;

import com.BookStoreApp.api.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
