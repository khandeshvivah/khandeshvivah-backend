package com.khandeshvivah.backend.service;

import com.khandeshvivah.backend.model.User;
import com.khandeshvivah.backend.repository.UserRepository;
import com.khandeshvivah.backend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    private final Map<String, String> otpStore = new ConcurrentHashMap<>();
    private final SecureRandom random = new SecureRandom();

    public String requestOtp(String phone) {
        int code = 1000 + random.nextInt(9000);
        String otp = String.valueOf(code);
        otpStore.put(phone, otp);
        System.out.println("DEBUG OTP for " + phone + " = " + otp);
        return otp;
    }

    public String verify(String phone, String otp) {
        String stored = otpStore.get(phone);
        if (stored == null || !stored.equals(otp)) {
            throw new RuntimeException("Invalid or expired OTP");
        }

        User user = userRepository.findByPhone(phone).orElse(null);
        if (user == null) {
            user = new User();
            user.setPhone(phone);
            user.setRole("USER");
            user = userRepository.save(user);
        }

        otpStore.remove(phone);
        return jwtUtil.generateToken(user.getId(), user.getPhone(), user.getRole());
    }
}
