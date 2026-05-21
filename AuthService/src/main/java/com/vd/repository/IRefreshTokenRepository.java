package com.vd.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vd.entity.RefreshTokenEntity;

public interface IRefreshTokenRepository extends JpaRepository<RefreshTokenEntity, Long> {

	Optional<RefreshTokenEntity> findByToken(String token);
	
	void deleteByToken(String token);
	
	void deleteByUsername(String username);
}