package com.quickserve.backend.controller;

import com.quickserve.backend.entity.Payment;
import com.quickserve.backend.enums.PaymentStatus;
import com.quickserve.backend.service.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public Payment createPayment(@RequestBody Payment payment) {

        return paymentService.createPayment(payment);
    }

    @GetMapping("/booking/{bookingId}")
    public Payment getPaymentByBooking(
            @PathVariable Long bookingId) {

        return paymentService.getPaymentByBooking(bookingId);
    }

    @PutMapping("/{paymentId}/status")
    public Payment updatePaymentStatus(
            @PathVariable Long paymentId,
            @RequestParam PaymentStatus status) {

        return paymentService.updatePaymentStatus(paymentId, status);
    }
}