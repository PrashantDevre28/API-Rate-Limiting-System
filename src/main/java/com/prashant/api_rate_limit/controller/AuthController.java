package com.prashant.api_rate_limit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.prashant.api_rate_limit.dto.LoginRequest;
import com.prashant.api_rate_limit.dto.RegisterRequest;
import com.prashant.api_rate_limit.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;
    

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
    	return userService.login(request);
    }
}