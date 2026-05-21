package com.vd.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vd.dto.ChangePasswordRequest;
import com.vd.dto.LoginRequest;
import com.vd.entity.UserEntity;
import com.vd.repository.IRefreshTokenRepository;
import com.vd.repository.IUserRepository;
import com.vd.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final IUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    

    private final IRefreshTokenRepository refreshTokenRepository;
    
    public void register(LoginRequest request) {

        UserEntity user = UserEntity	.builder()
                .username(request.getUsername())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .roleId(2l)
                .role("USER")
                .build();

        userRepository.save(user);
    }

    public String login(LoginRequest request) {

        UserEntity user = userRepository
                .findByUsername(request.getUsername())
                .orElseThrow();

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(user);
    }

    @Transactional
	public void changePassword(ChangePasswordRequest request) {

		UserEntity user = userRepository.findByUsername(request.getUsername())
				.orElseThrow(() -> new RuntimeException("User Not Found"));

		// Validate old password
		if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {

			throw new RuntimeException("Old Password Incorrect");
		}

		// Update password
		user.setPassword(passwordEncoder.encode(request.getNewPassword()));

		// Increment token version
		user.setTokenVersion(user.getTokenVersion() + 1);

		userRepository.save(user);

		// Delete all refresh tokens
		refreshTokenRepository.deleteByUsername(user.getUsername());
	}

}