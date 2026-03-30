package com.marketmaster.services.impl;

import com.marketmaster.models.User;
import com.marketmaster.services.IAuthService;
import java.util.ArrayList;
import java.util.List;

public class AuthServiceImpl implements IAuthService {
    private List<User> users = new ArrayList<>();

    public AuthServiceImpl() {
        // Hardcoded users for simplicity
        users.add(new User("devansh", "05092006", "ADMIN"));
        users.add(new User("itsdev", "cashier123", "CASHIER"));
    }

    @Override
    public User login(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.validatePassword(password)) {
                return u;
            }
        }
        return null;
    }
}