package com.quickserve.backend.repository;

import com.quickserve.backend.entity.SavedAddress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SavedAddressRepository extends JpaRepository<SavedAddress, Long> {

    List<SavedAddress> findByUserId(Long userId);

}