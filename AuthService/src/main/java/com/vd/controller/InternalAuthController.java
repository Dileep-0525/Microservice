package com.vd.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vd.dto.UserValidationResponse;
import com.vd.entity.UserEntity;
import com.vd.repository.IUserRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/internal/users")
@RequiredArgsConstructor
public class InternalAuthController {

    private final IUserRepository repository;

    @GetMapping("/{username}")
    public UserValidationResponse validate(
            @PathVariable String username) {

        UserEntity user =
                repository
                        .findByUsername(username)
                        .orElseThrow();

        UserValidationResponse response =
                new UserValidationResponse();

        response.setUsername(
                user.getUsername()
        );

        response.setTokenVersion(
                user.getTokenVersion()
        );

        return response;
    }
}