package com.example.BookMyShow.service;

import com.example.BookMyShow.config.SecurityConfig;
import com.example.BookMyShow.dto.AuthResponse;
import com.example.BookMyShow.dto.LoginRequest;
import com.example.BookMyShow.dto.RegisterRequest;
import com.example.BookMyShow.entity.RefreshToken;
import com.example.BookMyShow.entity.Role;
import com.example.BookMyShow.entity.User;
import com.example.BookMyShow.repository.RefreshTokenRepository;
import com.example.BookMyShow.repository.UserRepository;
import com.example.BookMyShow.util.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService{
    private final UserRepository userRepository;
    private final SecurityConfig securityConfig;
    private final JwtUtil jwtUtil;
    private final RefreshTokenService refreshTokenService;
    private final RefreshTokenRepository refreshTokenRepository;

    public AuthServiceImpl(UserRepository userRepository, SecurityConfig securityConfig, JwtUtil jwtUtil, RefreshTokenService refreshTokenService, RefreshTokenRepository refreshTokenRepository) {
        this.userRepository = userRepository;
        this.securityConfig = securityConfig;
        this.jwtUtil = jwtUtil;
        this.refreshTokenService = refreshTokenService;
        this.refreshTokenRepository = refreshTokenRepository;
    }

    @Override
    public String register(RegisterRequest request) {

        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(
                securityConfig.passwordEncoder().encode(request.getPassword())
        );

        if(request.getRole() != null){
            user.setRole(Role.valueOf(request.getRole().toUpperCase()));
        }else{
            user.setRole(Role.USER);
        }

        userRepository.save(user);

        return "User registered successfully";
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean isMatch = securityConfig.passwordEncoder()
                .matches(request.getPassword(), user.getPassword());

        if(!isMatch){
            throw new RuntimeException("Invalid credentials");
        }

        String accessToken = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        RefreshToken refreshToken =
                refreshTokenService.createRefreshToken(user);

        return new AuthResponse(
                accessToken,
                refreshToken.getToken(),
                "Bearer",
                user.getRole().name()
        );
    }

    @Override
    public void Logout(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        refreshTokenRepository.deleteByUser(user);
    }
}
