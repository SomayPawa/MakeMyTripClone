package com.example.BookMyShow.controller;

import com.example.BookMyShow.dto.AuthResponse;
import com.example.BookMyShow.dto.LoginRequest;
import com.example.BookMyShow.dto.RegisterRequest;
import com.example.BookMyShow.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/auth/register")
    public String register(@RequestBody RegisterRequest request){
        return authService.register(request);
    }

    @PostMapping("/auth/login")
    public AuthResponse login(@RequestBody LoginRequest request){
        return authService.login(request);
    }

    @PostMapping("/TimePass")
    public void somay(){
        System.out.println("somay");
    }

}
