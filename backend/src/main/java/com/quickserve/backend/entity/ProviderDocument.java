package com.quickserve.backend.entity;

import com.quickserve.backend.enums.VerificationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "provider_documents")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ProviderDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String documentType;

    private String documentUrl;

    private LocalDateTime uploadedAt;

    @Enumerated(EnumType.STRING)
    private VerificationStatus verificationStatus;

    @ManyToOne
    @JoinColumn(name = "provider_id")
    private Provider provider;

}