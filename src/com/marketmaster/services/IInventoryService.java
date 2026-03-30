package com.marketmaster.services;
import com.marketmaster.models.Product;
import com.marketmaster.exceptions.ItemNotFoundException;
import java.util.List;

public interface IInventoryService {
    void addProduct(Product product);
    void removeProduct(String productId) throws ItemNotFoundException;
    Product getProduct(String productId) throws ItemNotFoundException;
    List<Product> getAllProducts();
}