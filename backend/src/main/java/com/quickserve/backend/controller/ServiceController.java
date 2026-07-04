package com.quickserve.backend.controller;

import com.quickserve.backend.entity.ServiceEntity;
import com.quickserve.backend.service.ServiceService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/services")
public class ServiceController {

    @Autowired
    private ServiceService serviceService;

    @PostMapping
    public ServiceEntity addService(
            @Valid @RequestBody ServiceEntity service
    ) {

        return serviceService.addService(service);
    }

    @GetMapping
    public List<ServiceEntity> getAllServices() {

        return serviceService.getAllServices();
    }

    @GetMapping("/category/{id}")
    public List<ServiceEntity> getServicesByCategory(
            @PathVariable Long id
    ) {

        return serviceService.getServicesByCategory(id);
    }
}