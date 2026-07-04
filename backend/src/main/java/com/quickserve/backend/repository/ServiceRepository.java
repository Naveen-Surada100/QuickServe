package com.quickserve.backend.repository;

import com.quickserve.backend.entity.ServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceRepository
        extends JpaRepository<ServiceEntity, Long> {

    List<ServiceEntity> findByCategoryId(Long categoryId);
}