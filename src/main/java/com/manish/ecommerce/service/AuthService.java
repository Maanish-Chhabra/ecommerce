package com.manish.ecommerce.service;

import com.manish.ecommerce.dto.LoginRequest;
import com.manish.ecommerce.dto.RegisterRequest;

public interface AuthService {
    void register(RegisterRequest request);
    String login(LoginRequest request);
}