package com.quickserve.backend.controller;

import com.quickserve.backend.entity.Booking;
import com.quickserve.backend.enums.BookingStatus;
import com.quickserve.backend.service.BookingService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public Booking createBooking(@Valid @RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    @GetMapping("/user/{userId}")
    public List<Booking> getBookingsByUser(@PathVariable Long userId) {
        return bookingService.getBookingsByUser(userId);
    }

    @GetMapping("/provider/{providerId}")
    public List<Booking> getBookingsByProvider(@PathVariable Long providerId) {
        return bookingService.getBookingsByProvider(providerId);
    }

    @PutMapping("/{bookingId}/status")
    public Booking updateBookingStatus(
            @PathVariable Long bookingId,
            @RequestParam BookingStatus status) {

        return bookingService.updateBookingStatus(bookingId, status);
    }
}