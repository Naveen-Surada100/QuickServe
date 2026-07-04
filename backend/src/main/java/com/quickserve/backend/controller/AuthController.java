package com.quickserve.backend.controller;

import com.quickserve.backend.dto.AuthResponse;
import com.quickserve.backend.dto.SendOtpRequest;
import com.quickserve.backend.dto.VerifyOtpRequest;
import com.quickserve.backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")

public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/send-otp")
    public String sendOtp(@RequestBody SendOtpRequest request) {

        return authService.sendOtp(request);
    }

    @PostMapping("/verify-otp")
    public AuthResponse verifyOtp(@RequestBody VerifyOtpRequest request) {

        return authService.verifyOtp(request);
    }
}