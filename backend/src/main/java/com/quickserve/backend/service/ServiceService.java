package com.quickserve.backend.service;

import com.quickserve.backend.entity.ServiceEntity;
import com.quickserve.backend.repository.ServiceRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ServiceService {

    @Autowired
    private ServiceRepository serviceRepository;

    public ServiceEntity addService(ServiceEntity service) {

        service.setCreatedAt(LocalDateTime.now());

        return serviceRepository.save(service);
    }

    public List<ServiceEntity> getAllServices() {

        return serviceRepository.findAll();
    }

    public List<ServiceEntity> getServicesByCategory(Long categoryId) {

        return serviceRepository.findByCategoryId(categoryId);
    }
}