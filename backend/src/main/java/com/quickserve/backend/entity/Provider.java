package com.quickserve.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "providers")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Provider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Business name is required")
    private String businessName;

    @NotBlank(message = "Experience is required")
    private String experience;

    @NotBlank(message = "Description is required")
    @Column(columnDefinition = "TEXT")
    private String description;

    @NotBlank(message = "Availability is required")
    private String availability;

    @NotBlank(message = "Address is required")
    private String address;

    private String profileImage;

    private Double rating;

    private Integer completedJobs;

    private Boolean verified;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}