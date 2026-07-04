package com.quickserve.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class VerifyOtpRequest {

    private String phone;

    private String otp;

}