package com.vd.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vd.entity.UserEntity;

public interface IUserRepository extends JpaRepository<UserEntity, Long>{

	Optional<UserEntity> findByUsername(String username);
	
}
