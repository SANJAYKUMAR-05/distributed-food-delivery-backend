package com.fooddelivery.demo.auth.service;

import com.fooddelivery.demo.auth.dto.AuthResponse;
import com.fooddelivery.demo.auth.dto.LoginRequest;
import com.fooddelivery.demo.auth.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}