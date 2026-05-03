package com.BookStoreApp.api.service.impl;

import com.BookStoreApp.api.repository.BookRepository;
import com.BookStoreApp.api.repository.CustomerRepository;
import com.BookStoreApp.api.repository.PurchaseRepository;
import com.BookStoreApp.api.model.Book;
import com.BookStoreApp.api.model.Customer;
import com.BookStoreApp.api.model.Purchase;
import com.BookStoreApp.api.service.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PurchaseServiceImpl implements PurchaseService {
    @Autowired
    private PurchaseRepository purchaseRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private BookRepository bookRepository;

    @Override
    public Purchase purchaseBook(Long customerId, Long bookId) {
        Customer customer = customerRepository.findById(customerId).orElseThrow();
        Book book = bookRepository.findById(bookId).orElseThrow();

        Purchase purchase = new Purchase();
        purchase.setCustomer(customer);
        purchase.setBook(book);
        purchase.setPurchaseDate(LocalDateTime.now());

        return purchaseRepository.save(purchase);
    }

    @Override
    public List<Purchase> readAllPurchasedBooks() {
        return purchaseRepository.findAll();
    }
}
