package com.vd.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vd.entity.UserProfileEntity;

public interface IUserProfileRepository extends JpaRepository<UserProfileEntity, Long> {
}