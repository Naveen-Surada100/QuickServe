package com.quickserve.backend.controller;

import com.quickserve.backend.entity.Provider;
import com.quickserve.backend.service.ProviderService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/providers")
public class ProviderController {

    @Autowired
    private ProviderService providerService;

    @PostMapping
    public Provider addProvider(@Valid @RequestBody Provider provider) {
        return providerService.addProvider(provider);
    }

    @GetMapping
    public List<Provider> getAllProviders() {
        return providerService.getAllProviders();
    }

    @GetMapping("/{id}")
    public Provider getProviderById(@PathVariable Long id) {
        return providerService.getProviderById(id);
    }

    @PutMapping("/{id}")
    public Provider updateProvider(
            @PathVariable Long id,
            @Valid @RequestBody Provider provider) {

        return providerService.updateProvider(id, provider);
    }
}