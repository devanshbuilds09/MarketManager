package com.marketmaster.services.impl;

import com.marketmaster.models.Product;
import com.marketmaster.services.IInventoryService;
import com.marketmaster.exceptions.ItemNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class InventoryServiceImpl implements IInventoryService {
    // In a real app, this list would be loaded from a file
    private List<Product> inventory = new ArrayList<>();

    public InventoryServiceImpl() {
        // Dummy data for demonstration
        inventory.add(new Product("P001", "Milk", 2.50, 100));
        inventory.add(new Product("P002", "Bread", 1.50, 50));
        inventory.add(new Product("P003", "Eggs", 3.00, 200));
    }

    @Override
    public void addProduct(Product product) {
        inventory.add(product);
        System.out.println("Product added successfully.");
    }

    @Override
    public void removeProduct(String productId) throws ItemNotFoundException {
        inventory.removeIf(p -> p.getId().equals(productId));
    }

    @Override
    public Product getProduct(String productId) throws ItemNotFoundException {
        return inventory.stream()
                .filter(p -> p.getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new ItemNotFoundException("Product ID not found: " + productId));
    }

    @Override
    public List<Product> getAllProducts() {
        return inventory;
    }
}