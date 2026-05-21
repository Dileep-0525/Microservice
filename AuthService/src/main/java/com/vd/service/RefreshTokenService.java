package com.vd.service;

import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vd.entity.RefreshTokenEntity;
import com.vd.repository.IRefreshTokenRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

	private final IRefreshTokenRepository repository;

	// 7 days
	private static final long REFRESH_TOKEN_DURATION = 7 * 24 * 60 * 60;

	/**
	 * Create Refresh Token
	 */
	public RefreshTokenEntity createRefreshToken(String username) {

		RefreshTokenEntity refreshToken = new RefreshTokenEntity();

		refreshToken.setUsername(username);

		refreshToken.setToken(UUID.randomUUID().toString());

		refreshToken.setExpiryDate(Instant.now().plusSeconds(REFRESH_TOKEN_DURATION));

		return repository.save(refreshToken);
	}

	/**
	 * Validate Refresh Token
	 */
	public RefreshTokenEntity verifyRefreshToken(String token) {

		RefreshTokenEntity refreshToken = repository.findByToken(token)
				.orElseThrow(() -> new RuntimeException("Invalid Refresh Token"));

		if (refreshToken.getExpiryDate().isBefore(Instant.now())) {

			repository.delete(refreshToken);

			throw new RuntimeException("Refresh Token Expired");
		}

		return refreshToken;
	}
	
	@Transactional
	public void logout(String token) {

		repository.deleteByToken(token);
	}
}