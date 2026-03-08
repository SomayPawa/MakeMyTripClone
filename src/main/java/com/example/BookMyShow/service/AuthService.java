package com.example.BookMyShow.service;

import com.example.BookMyShow.dto.AuthResponse;
import com.example.BookMyShow.dto.LoginRequest;
import com.example.BookMyShow.dto.RegisterRequest;

public interface AuthService {
    String register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    void Logout(String email);
}
