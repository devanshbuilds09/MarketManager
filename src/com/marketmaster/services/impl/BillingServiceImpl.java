package com.marketmaster.services.impl;

import com.marketmaster.models.CartItem;
import com.marketmaster.services.IBillingService;
import java.util.List;

public class BillingServiceImpl implements IBillingService {

    @Override
    public double calculateTotal(List<CartItem> cart) {
        return cart.stream().mapToDouble(CartItem::getTotalPrice).sum();
    }

    @Override
    public void generateReceipt(List<CartItem> cart, double total) {
        System.out.println("\n=========== RECEIPT ===========");
        System.out.printf("%-15s %-10s %-10s%n", "Item", "Qty", "Price");
        System.out.println("-------------------------------");
        for (CartItem item : cart) {
            System.out.printf("%-15s %-10d $%-10.2f%n", 
                item.getProduct().getName(), 
                item.getQuantity(), 
                item.getTotalPrice());
        }
        System.out.println("-------------------------------");
        System.out.printf("TOTAL AMOUNT: $%.2f%n", total);
        System.out.println("===============================\n");
    }
}