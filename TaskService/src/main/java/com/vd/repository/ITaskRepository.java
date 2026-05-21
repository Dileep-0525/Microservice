package com.vd.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vd.entity.TaskEntity;

@Repository
public interface ITaskRepository extends JpaRepository<TaskEntity, Long> {
	
	List<TaskEntity> findByCreatedBy(
            String createdBy
    );

	
}