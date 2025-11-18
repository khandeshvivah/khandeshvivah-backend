package com.khandeshvivah.backend.controller;

import com.khandeshvivah.backend.dto.AuthRequestDto;
import com.khandeshvivah.backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/request-otp")
    public String requestOtp(@RequestBody AuthRequestDto dto) {
        return authService.requestOtp(dto.getPhone());
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestBody AuthRequestDto dto) {
        return authService.verify(dto.getPhone(), dto.getOtp());
    }

    // debug
    @GetMapping("/debug")
    public String debug() { return "auth debug ok"; }
}
