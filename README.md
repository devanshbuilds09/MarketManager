# MarketManager - Supermarket Management System

## 📌 Project Overview
**MarketManager** is a robust, console-based Java application designed to digitize the daily operations of a supermarket. It addresses common challenges such as manual inventory tracking errors, slow billing processes, and lack of sales data visibility.

The project implements **Object-Oriented Programming (OOP)** principles and follows a modular **MVC (Model-View-Controller)** inspired architecture to ensure scalability and code maintainability.

## 🚀 Key Features

### Functional Modules
1.  **Authentication Module**
    * Role-based login (Admin vs. Cashier).
    * Secure credential validation.
2.  **Inventory Management (Admin)**
    * Add new products with ID, Name, Price, and Stock.
    * View real-time stock levels.
    * Prevents duplicate product IDs.
3.  **Point of Sale / Billing (Cashier)**
    * Scan/Add items to a cart using Product ID.
    * Automatic calculation of totals.
    * Stock validation (cannot sell more than available).
    * Receipt generation in the console.

### Non-Functional Features
* **Persistence:** Transaction logs are saved to `system_logs.txt`.
* **Validation:** Input handling to prevent crashes (e.g., entering text instead of numbers).
* **Scalability:** Modular package structure (`com.marketmaster.*`) allowing easy addition of features.

## 🛠️ Technologies & Tools Used
* **Language:** Java (JDK 17+)
* **Paradigm:** Object-Oriented Programming (OOP)
* **IDE:** VS Code 
* **Version Control:** Git & GitHub

## 📂 Project Structure


```text
src/com/marketmaster
├── main/           # Entry point (App.java)
├── models/         # Data entities (Product, User, Bill, CartItem)
├── services/       # Interfaces (Business Logic Abstraction)
├── services/impl/  # Concrete Implementations of logic
├── utils/          # Helpers (FileLogger, InputValidator)
└── exceptions/     # Custom Error Handling
