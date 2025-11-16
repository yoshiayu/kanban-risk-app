package com.example.kanban_risk_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.kanban_risk_app.entity.Project;
import com.example.kanban_risk_app.repository.ProjectRepository;

@Controller
public class ProjectController {

	private final ProjectRepository projectRepository;

	public ProjectController(ProjectRepository projectRepository) {
		this.projectRepository = projectRepository;
	}

	@GetMapping("/projects")
	public String listProjects(Model model) {
		model.addAttribute("projects", projectRepository.findAll());
		model.addAttribute("project", new Project());
		model.addAttribute("pageTitle", "案件一覧");
		return "projects";
	}

	@PostMapping("/projects")
	public String createProject(@ModelAttribute Project project) {
		projectRepository.save(project);
		return "redirect:/projects";
	}
}