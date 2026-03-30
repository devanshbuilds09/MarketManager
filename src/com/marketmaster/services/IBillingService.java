package com.marketmaster.services;
import com.marketmaster.models.CartItem;
import java.util.List;

public interface IBillingService {
    double calculateTotal(List<CartItem> cart);
    void generateReceipt(List<CartItem> cart, double total);
}