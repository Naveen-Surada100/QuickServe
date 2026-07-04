package com.quickserve.backend.service;

import com.quickserve.backend.entity.Payment;
import com.quickserve.backend.enums.PaymentStatus;
import com.quickserve.backend.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public Payment createPayment(Payment payment) {

        payment.setCreatedAt(LocalDateTime.now());

        if (payment.getPaymentStatus() == null) {
            payment.setPaymentStatus(PaymentStatus.PENDING);
        }

        return paymentRepository.save(payment);
    }

    public Payment getPaymentByBooking(Long bookingId) {

        return paymentRepository.findByBookingId(bookingId)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found"));
    }

    public Payment updatePaymentStatus(Long paymentId,
                                       PaymentStatus status) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found"));

        payment.setPaymentStatus(status);

        return paymentRepository.save(payment);
    }
}