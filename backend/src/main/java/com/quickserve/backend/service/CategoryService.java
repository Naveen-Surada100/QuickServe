package com.quickserve.backend.service;

import com.quickserve.backend.entity.ServiceCategory;
import com.quickserve.backend.repository.ServiceCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private ServiceCategoryRepository categoryRepository;

    public ServiceCategory addCategory(ServiceCategory category) {

        category.setCreatedAt(LocalDateTime.now());

        return categoryRepository.save(category);
    }

    public List<ServiceCategory> getAllCategories() {

        return categoryRepository.findAll();
    }
}