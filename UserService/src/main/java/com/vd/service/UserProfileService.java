package com.vd.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vd.dto.UserProfileRequest;
import com.vd.entity.UserProfileEntity;
import com.vd.repository.IUserProfileRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserProfileService {

    private final IUserProfileRepository repository;

    public UserProfileEntity create(
            UserProfileRequest request) {

        UserProfileEntity profile =
                UserProfileEntity.builder()
                        .name(request.getName())
                        .email(request.getEmail())
                        .department(request.getDepartment())
                        .role(request.getRole())
                        .build();

        return repository.save(profile);
    }

    public List<UserProfileEntity> getAll() {
        return repository.findAll();
    }

    public UserProfileEntity getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        ));
    }
}
