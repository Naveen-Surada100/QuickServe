package com.quickserve.backend.repository;

import com.quickserve.backend.entity.Booking;
import com.quickserve.backend.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);

    List<Booking> findByServiceProviderId(Long providerId);

    List<Booking> findByStatus(BookingStatus status);
}