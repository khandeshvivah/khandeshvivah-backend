package com.khandeshvivah.backend.service;

import com.khandeshvivah.backend.dto.ProfileDto;
import com.khandeshvivah.backend.model.Profile;
import com.khandeshvivah.backend.model.User;
import com.khandeshvivah.backend.repository.ProfileRepository;
import com.khandeshvivah.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private UserRepository userRepository;

   public Profile createOrUpdateProfile(Long userId, ProfileDto dto) {
    User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

    // build a typed probe to avoid anonymous-subclass generics issue
    Profile probe = new Profile();
    probe.setUser(user);

    Optional<Profile> existing = profileRepository.findAll(Example.of(probe)).stream().findFirst();

    Profile p = existing.orElseGet(() -> {
        Profile np = new Profile();
        np.setUser(user);
        return np;
    });

    p.setName(dto.getName());
    p.setGender(dto.getGender());
    p.setAge(dto.getAge());
    p.setDistrict(dto.getDistrict());
    p.setTaluka(dto.getTaluka());
    p.setVillage(dto.getVillage());
    p.setEducation(dto.getEducation());
    p.setProfession(dto.getProfession());
    p.setPrimaryPhotoUrl(dto.getPrimaryPhotoUrl());
    if (p.getStatus() == null) p.setStatus("PENDING");
    return profileRepository.save(p);
}


    public Optional<Profile> findByUserId(Long userId) {
        User u = new User();
        u.setId(userId);

        Profile probe = new Profile();
        probe.setUser(u);

        return profileRepository.findAll(Example.of(probe)).stream().findFirst();
    }


    public Profile getProfilePublic(Long id) {
        Profile p = profileRepository.findById(id).orElseThrow(() -> new RuntimeException("Profile not found"));
        if (!"APPROVED".equalsIgnoreCase(p.getStatus())) throw new RuntimeException("Profile not available");
        return p;
    }

    public Page<Profile> search(String district, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return profileRepository.findByDistrictContainingIgnoreCaseAndStatus(district, "APPROVED", pageable);
    }
}
