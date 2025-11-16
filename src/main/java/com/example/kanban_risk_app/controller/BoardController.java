package com.example.kanban_risk_app.controller;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.kanban_risk_app.entity.Project;
import com.example.kanban_risk_app.entity.Task;
import com.example.kanban_risk_app.entity.TaskStatus;
import com.example.kanban_risk_app.entity.User;
import com.example.kanban_risk_app.repository.ProjectRepository;
import com.example.kanban_risk_app.repository.TaskRepository;
import com.example.kanban_risk_app.repository.UserRepository;

@Controller
public class BoardController {

	private final ProjectRepository projectRepository;
	private final TaskRepository taskRepository;
	private final UserRepository userRepository;

	public BoardController(ProjectRepository projectRepository,
			TaskRepository taskRepository,
			UserRepository userRepository) {
		this.projectRepository = projectRepository;
		this.taskRepository = taskRepository;
		this.userRepository = userRepository;
	}

	@GetMapping("/board")
	public String board(@RequestParam("projectId") Long projectId,
			Model model) {

		Project project = projectRepository.findById(projectId)
				.orElseThrow(() -> new IllegalArgumentException("Project not found: " + projectId));

		List<Task> tasks = taskRepository.findByProject(project);
		List<User> users = userRepository.findAll();

		// ステータス別にグルーピング（画面用）
		Map<TaskStatus, List<Task>> tasksByStatus = new EnumMap<>(TaskStatus.class);
		for (TaskStatus status : TaskStatus.values()) {
			tasksByStatus.put(status, tasks.stream()
					.filter(t -> t.getStatus() == status)
					.toList());
		}

		model.addAttribute("project", project);
		model.addAttribute("tasksByStatus", tasksByStatus);
		model.addAttribute("users", users);
		model.addAttribute("pageTitle", "カンバンボード");

		return "board";
	}
}