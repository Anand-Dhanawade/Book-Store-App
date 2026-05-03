package com.BookStoreApp.api.controller;

import com.BookStoreApp.api.model.Purchase;
import com.BookStoreApp.api.service.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchase")
public class PurchaseController {
    @Autowired
    private PurchaseService purchaseService;

    @PostMapping("/{customerId}/{bookId}")
    public Purchase purchaseBook(@PathVariable Long customerId, @PathVariable Long bookId) {
        return purchaseService.purchaseBook(customerId, bookId);
    }
    @GetMapping
    public List<Purchase> readAllPurchasedBooks(){
        return purchaseService.readAllPurchasedBooks();
    }
}
