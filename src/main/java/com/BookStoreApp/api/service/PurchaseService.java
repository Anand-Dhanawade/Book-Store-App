package com.BookStoreApp.api.service;

import com.BookStoreApp.api.model.Purchase;

import java.util.List;

public interface PurchaseService {
    Purchase purchaseBook(Long customerId, Long bookId);

    List<Purchase> readAllPurchasedBooks();
}
