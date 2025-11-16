package com.example.kanban_risk_app.controller;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.kanban_risk_app.entity.Task;
import com.example.kanban_risk_app.entity.TaskStatus;
import com.example.kanban_risk_app.repository.TaskRepository;
import com.example.kanban_risk_app.repository.UserRepository;

@RestController
@RequestMapping("/api/tasks")
public class TaskApiController {

	private final TaskRepository taskRepository;
	private final UserRepository userRepository;

	public TaskApiController(TaskRepository taskRepository,
			UserRepository userRepository) {
		this.taskRepository = taskRepository;
		this.userRepository = userRepository;
	}

	// カードクリック時のモーダル用
	@GetMapping("/{id}")
	public ResponseEntity<?> getTask(@PathVariable Long id) {
		Task task = taskRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Task not found"));

		return ResponseEntity.ok(Map.of(
				"id", task.getId(),
				"title", task.getTitle(),
				"description", task.getDescription(),
				"assigneeId", task.getAssignee() != null ? task.getAssignee().getId() : null,
				"dueDate", task.getDueDate() != null ? task.getDueDate().toString() : null,
				"estimateHours", task.getEstimateHours(),
				"status", task.getStatus().name()));
	}

	// ステータス変更（DnD用）
	@PutMapping("/{id}/status")
	public ResponseEntity<?> updateStatus(@PathVariable Long id,
			@RequestBody Map<String, String> body) {
		Task task = taskRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Task not found"));

		String statusStr = body.get("status");
		TaskStatus status = TaskStatus.valueOf(statusStr);
		task.setStatus(status);
		taskRepository.save(task);

		return ResponseEntity.ok(Map.of(
				"id", task.getId(),
				"status", task.getStatus().name()));
	}

	// モーダルからの編集保存
	@PutMapping("/{id}")
	public ResponseEntity<?> updateTask(@PathVariable Long id,
			@RequestBody Map<String, Object> body) {

		Task task = taskRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Task not found"));

		String title = (String) body.get("title");
		String description = (String) body.get("description");
		String dueDateStr = (String) body.get("dueDate");
		String statusStr = (String) body.get("status");
		Number estimateNum = (Number) body.get("estimateHours");
		Number assigneeIdNum = (Number) body.get("assigneeId");

		task.setTitle(title);
		task.setDescription(description);

		if (dueDateStr != null && !dueDateStr.isBlank()) {
			task.setDueDate(LocalDate.parse(dueDateStr));
		} else {
			task.setDueDate(null);
		}

		if (statusStr != null) {
			task.setStatus(TaskStatus.valueOf(statusStr));
		}

		if (estimateNum != null) {
			task.setEstimateHours(estimateNum.doubleValue());
		} else {
			task.setEstimateHours(null);
		}

		if (assigneeIdNum != null) {
			Long assigneeId = assigneeIdNum.longValue();
			task.setAssignee(userRepository.findById(assigneeId).orElse(null));
		} else {
			task.setAssignee(null);
		}

		taskRepository.save(task);

		return ResponseEntity.ok(Map.of(
				"id", task.getId(),
				"title", task.getTitle()));
	}
}