package com.khandeshvivah.backend.dto;

public class AuthRequestDto {
    private String phone;
    private String otp;

    public AuthRequestDto() {}

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getOtp() { return otp; }
    public void setOtp(String otp) { this.otp = otp; }
}
