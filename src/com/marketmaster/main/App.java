package com.marketmaster.main;

import com.marketmaster.models.*;
import com.marketmaster.services.*;
import com.marketmaster.services.impl.*;
import com.marketmaster.exceptions.*;
import com.marketmaster.utils.FileLogger;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    private static IInventoryService inventoryService = new InventoryServiceImpl();
    private static IBillingService billingService = new BillingServiceImpl();
    private static IAuthService authService = new AuthServiceImpl();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to MarketMaster System");
        
        User currentUser = null;
        while(currentUser == null) {
            System.out.print("Enter Username: ");
            String user = scanner.next();
            System.out.print("Enter Password: ");
            String pass = scanner.next();
            
            currentUser = authService.login(user, pass);
            if(currentUser == null) System.out.println("Invalid credentials!");
        }

        FileLogger.log("User logged in: " + currentUser.getUsername());

        if(currentUser.getRole().equals("ADMIN")) {
            adminMenu();
        } else {
            cashierMenu();
        }
    }

    private static void adminMenu() {
        while(true) {
            System.out.println("\n1. View Inventory\n2. Add Product\n3. Exit");
            int choice = scanner.nextInt();
            if(choice == 3) break;
            
            switch(choice) {
                case 1:
                    inventoryService.getAllProducts().forEach(System.out::println);
                    break;
                case 2:
                    System.out.println("Enter ID, Name, Price, Stock:");
                    String id = scanner.next();
                    String name = scanner.next();
                    double price = scanner.nextDouble();
                    int stock = scanner.nextInt();
                    inventoryService.addProduct(new Product(id, name, price, stock));
                    break;
            }
        }
    }

    private static void cashierMenu() {
        List<CartItem> cart = new ArrayList<>();
        while(true) {
            System.out.println("\n1. Add Item to Cart\n2. Generate Bill\n3. Exit");
            int choice = scanner.nextInt();
            
            if(choice == 3) break;
            
            if(choice == 1) {
                System.out.print("Enter Product ID: ");
                String pid = scanner.next();
                try {
                    Product p = inventoryService.getProduct(pid);
                    System.out.print("Enter Quantity: ");
                    int qty = scanner.nextInt();
                    cart.add(new CartItem(p, qty));
                    System.out.println("Added to cart.");
                } catch (ItemNotFoundException e) {
                    System.out.println(e.getMessage());
                }
            } else if (choice == 2) {
                double total = billingService.calculateTotal(cart);
                billingService.generateReceipt(cart, total);
                FileLogger.log("Sale completed. Total: " + total);
                cart.clear(); // Reset for next customer
            }
        }
    }
}