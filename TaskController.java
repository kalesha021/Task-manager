package com.minijira.taskmanager.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.minijira.taskmanager.dto.CreateTaskRequest;
import com.minijira.taskmanager.entity.Task;
import com.minijira.taskmanager.entity.TaskStatus;
import com.minijira.taskmanager.service.TaskService;
import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

	private final TaskService taskService;

	@PostMapping
	public ResponseEntity<Task> createTask(@RequestBody CreateTaskRequest request) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		Task task = taskService.createTask(auth.getName(), request.getDepartmentId(), request.getTitle(),
				request.getDescription());
		return ResponseEntity.status(201).body(task);
	}

	@GetMapping
	public ResponseEntity<List<Task>> getMyTasks() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		return ResponseEntity.ok(taskService.getMyTasks(auth.getName()));
	}

	@PutMapping("/{id}/status")
	public ResponseEntity<Task> updateStatus(@PathVariable Long id, @RequestParam TaskStatus status) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		return ResponseEntity.ok(taskService.updateStatus(id, status, auth.getName()));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		taskService.deleteTask(id, auth.getName());
		return ResponseEntity.noContent().build(); // Returns 204 No Content
	}
}