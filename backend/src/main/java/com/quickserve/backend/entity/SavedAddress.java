package com.quickserve.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "saved_addresses")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class SavedAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String fullAddress;

    private String city;

    private String pincode;

    private String label;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}