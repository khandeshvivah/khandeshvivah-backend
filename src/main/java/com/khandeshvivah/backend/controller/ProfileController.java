package com.khandeshvivah.backend.controller;

import com.khandeshvivah.backend.dto.ProfileDto;
import com.khandeshvivah.backend.model.Profile;
import com.khandeshvivah.backend.service.ProfileService;
import io.jsonwebtoken.Claims;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/v1/profiles")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @PostMapping
    public ResponseEntity<?> createProfile(HttpServletRequest request, @RequestBody ProfileDto dto) {
        // debug: show security principal and request claims
        Object principal = SecurityContextHolder.getContext().getAuthentication() != null
            ? SecurityContextHolder.getContext().getAuthentication().getPrincipal()
            : null;
        System.out.println("createProfile: principal=" + principal + ", requestURI=" + request.getRequestURI());

        Claims claims = (Claims) request.getAttribute("claims");
        if (claims == null) {
            System.out.println("createProfile: claims NULL");
            return ResponseEntity.status(401).body("Unauthorized - missing claims");
        }

        Long userId;
        try {
            userId = Long.parseLong(claims.getSubject());
        } catch (Exception e) {
            return ResponseEntity.status(400).body("Invalid token subject");
        }

        Profile saved = profileService.createOrUpdateProfile(userId, dto);
        return ResponseEntity.ok(saved);
    }


    @GetMapping("/me")
    public ResponseEntity<?> getMyProfile(HttpServletRequest request) {
        Claims claims = (Claims) request.getAttribute("claims");
        if (claims == null) return ResponseEntity.status(401).body("Unauthorized");
        Long userId = Long.parseLong(claims.getSubject());

        Optional<Profile> opt = profileService.findByUserId(userId);
        if (opt.isPresent()) {
            return ResponseEntity.ok(opt.get());
        } else {
            return ResponseEntity.ok("No profile");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPublicProfile(@PathVariable Long id) {
        try {
            Profile p = profileService.getProfilePublic(id);
            return ResponseEntity.ok(p);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam(defaultValue = "") String district,
                                    @RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "20") int limit) {
        Page<Profile> results = profileService.search(district, page, limit);
        return ResponseEntity.ok(results);
    }
}
