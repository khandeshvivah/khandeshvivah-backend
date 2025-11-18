package com.khandeshvivah.backend.repository;

import com.khandeshvivah.backend.model.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
    Page<Profile> findByDistrictContainingIgnoreCaseAndStatus(String district, String status, Pageable pageable);
}
