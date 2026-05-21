package com.vd.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vd.dto.ErrorResponse;
import com.vd.dto.TaskRequest;
import com.vd.entity.TaskEntity;
import com.vd.service.TaskService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

	private final TaskService service;

	/**
	 * Create Task
	 */
	@PostMapping
	public ResponseEntity<TaskEntity> create(

			@RequestBody TaskRequest request,

			@RequestHeader("X-Authenticated-User") String username)

			throws Exception {

		return ResponseEntity.ok(service.create(request, username));
	}

	/**
	 * ADMIN → Get All Tasks
	 */
	@GetMapping("/all")
	public ResponseEntity<?> getAllTasks(

			@RequestHeader("X-Role") String role) {

		if (!role.equals("ADMIN")) {

			return ResponseEntity.status(403).body(new ErrorResponse(403, "Access Denied"));
		}

		return ResponseEntity.ok(service.getAll());
	}

	/**
	 * USER → My Tasks
	 */
	@GetMapping("/my")
	public ResponseEntity<?> myTasks(
			@RequestHeader("X-Authenticated-User") String username) {

		return ResponseEntity.ok(service.getTasksByUser(username));
	}

	/**
	 * ADMIN → Delete Task
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteTask(
			@PathVariable Long id,
			@RequestHeader("X-Role") String role) {

		if (!role.equals("ADMIN")) {

			return ResponseEntity.status(403).body(new ErrorResponse(403, "Only ADMIN can delete"));
		}

		service.deleteTask(id);

		return ResponseEntity.ok("Task Deleted");
	}
}