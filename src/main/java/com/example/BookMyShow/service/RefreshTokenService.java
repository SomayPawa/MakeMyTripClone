package com.example.BookMyShow.service;

import com.example.BookMyShow.entity.RefreshToken;
import com.example.BookMyShow.entity.User;

public interface RefreshTokenService {
    RefreshToken createRefreshToken(User user);
    RefreshToken verifyRefreshToken(String token);
}
