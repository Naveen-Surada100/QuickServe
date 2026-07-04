package com.quickserve.backend.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProtectedController {

    @GetMapping("/profile")
    public String profile(Authentication authentication) {

        return "Logged in user: " + authentication.getName();
    }
}