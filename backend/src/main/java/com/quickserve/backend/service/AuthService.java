package com.quickserve.backend.service;

import com.quickserve.backend.dto.AuthResponse;
import com.quickserve.backend.dto.SendOtpRequest;
import com.quickserve.backend.dto.VerifyOtpRequest;
import com.quickserve.backend.entity.OtpVerification;
import com.quickserve.backend.entity.User;
import com.quickserve.backend.enums.Role;
import com.quickserve.backend.repository.OtpVerificationRepository;
import com.quickserve.backend.repository.UserRepository;
import com.quickserve.backend.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OtpVerificationRepository otpRepository;

    @Autowired
    private JwtUtil jwtUtil;

    public String sendOtp(SendOtpRequest request) {

        String otp = String.valueOf(
                100000 + new Random().nextInt(900000)
        );

        OtpVerification otpVerification = OtpVerification.builder()
                .phone(request.getPhone())
                .otp(otp)
                .expiryTime(LocalDateTime.now().plusMinutes(5))
                .verified(false)
                .build();

        otpRepository.save(otpVerification);

        System.out.println("OTP : " + otp);

        return "OTP sent successfully";
    }

    public AuthResponse verifyOtp(VerifyOtpRequest request) {

        OtpVerification otpData = otpRepository
                .findTopByPhoneOrderByIdDesc(request.getPhone())
                .orElseThrow(() ->
                        new RuntimeException("OTP not found"));

        if (!otpData.getOtp().equals(request.getOtp())) {
            throw new RuntimeException("Invalid OTP");
        }

        if (otpData.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        otpData.setVerified(true);
        otpRepository.save(otpData);

        User user = userRepository
                .findByPhone(request.getPhone())
                .orElseGet(() -> {

                    User newUser = User.builder()
                            .phone(request.getPhone())
                            .role(Role.USER)
                            .createdAt(LocalDateTime.now())
                            .build();

                    return userRepository.save(newUser);
                });

        String token = jwtUtil.generateToken(user.getPhone());

        return new AuthResponse(
                token,
                "Login successful"
        );
    }
}