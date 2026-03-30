package com.marketmaster.models;
import java.util.List;
import java.time.LocalDateTime;

public class Bill {
    private int billId;
    private List<CartItem> items;
    private double totalAmount;
    private LocalDateTime date;

    public Bill(int billId, List<CartItem> items, double totalAmount) {
        this.billId = billId;
        this.items = items;
        this.totalAmount = totalAmount;
        this.date = LocalDateTime.now();
    }
    // Getters omitted for brevity
}