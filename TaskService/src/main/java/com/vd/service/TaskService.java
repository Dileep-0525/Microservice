package com.vd.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vd.client.UserServiceClient;
import com.vd.dto.TaskCreatedEvent;
import com.vd.dto.TaskRequest;
import com.vd.dto.UserProfileResponse;
import com.vd.entity.TaskEntity;
import com.vd.producer.TaskEventProducer;
import com.vd.repository.ITaskRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final ITaskRepository repository;
    private final UserServiceClient userServiceClient;
    private final TaskEventProducer producer;

//	public TaskEntity create(TaskRequest request) throws Exception {
//		UserProfileResponse user = userServiceClient.getUser(request.getUserId()).get();
//		TaskEntity task = TaskEntity.builder().title(request.getTitle()).description(request.getDescription())
//				.userId(user.getId()).status("TODO").build();
//		return repository.save(task);
//	}
    
    
    public TaskEntity create(
            TaskRequest request,
            String authorizationHeader)
            throws Exception {

        UserProfileResponse user = userServiceClient.getUser(
                                request.getUserId(),
                                authorizationHeader )
                        .get();

        System.out.println(
                "User Response: " + user.getName()
        );

        TaskEntity task = TaskEntity.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .userId(user.getId())
                .status("TODO")
                .build();
        
        TaskEntity savedTask = repository.save(task);

        TaskCreatedEvent event =
                TaskCreatedEvent.builder()
                        .taskId(savedTask.getId())
                        .title(savedTask.getTitle())
                        .userId(savedTask.getUserId())
                        .status(savedTask.getStatus())
                        .build();

        producer.publishTaskCreatedEvent(event);

        return savedTask;
    }
	
    /**
     * Get Task By Id
     */
    public TaskEntity getTaskById(
            Long id) {

        return repository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Task Not Found"
                        )
                );
    }

    /**
     * Update Task
     */
    public TaskEntity updateTask(
            Long id,
            TaskEntity updatedTask) {

        TaskEntity existingTask =
                getTaskById(id);

        existingTask.setTitle(
                updatedTask.getTitle()
        );

        existingTask.setDescription(
                updatedTask.getDescription()
        );

        existingTask.setStatus(
                updatedTask.getStatus()
        );

        return repository.save(
                existingTask
        );
    }

    /**
     * Get Tasks By Username
     */
    public List<TaskEntity> getTasksByUser(
            String username) {

        return repository
                .findByCreatedBy(username);
    }


    public List<TaskEntity> getAll() {
        return repository.findAll();
    }

	public void deleteTask(Long id) {
		repository.deleteById(id);
	}
}