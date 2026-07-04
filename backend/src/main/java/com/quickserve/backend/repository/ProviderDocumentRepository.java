package com.quickserve.backend.repository;

import com.quickserve.backend.entity.ProviderDocument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProviderDocumentRepository extends JpaRepository<ProviderDocument, Long> {
}