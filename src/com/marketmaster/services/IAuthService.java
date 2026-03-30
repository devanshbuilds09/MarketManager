package com.marketmaster.services;
import com.marketmaster.models.User;

public interface IAuthService {
    User login(String username, String password);
}