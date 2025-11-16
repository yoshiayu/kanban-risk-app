package com.example.kanban_risk_app.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.kanban_risk_app.entity.Project;
import com.example.kanban_risk_app.entity.Risk;
import com.example.kanban_risk_app.entity.RiskProbability;
import com.example.kanban_risk_app.entity.RiskSeverity;
import com.example.kanban_risk_app.entity.RiskStatus;
import com.example.kanban_risk_app.repository.ProjectRepository;
import com.example.kanban_risk_app.repository.RiskRepository;

@Controller
public class RiskController {

	private final ProjectRepository projectRepository;
	private final RiskRepository riskRepository;

	public RiskController(ProjectRepository projectRepository,
			RiskRepository riskRepository) {
		this.projectRepository = projectRepository;
		this.riskRepository = riskRepository;
	}

	@GetMapping("/risks")
	public String listRisks(@RequestParam("projectId") Long projectId,
			Model model) {

		Project project = projectRepository.findById(projectId)
				.orElseThrow(() -> new IllegalArgumentException("Project not found"));

		List<Risk> risks = riskRepository.findByProject(project);

		model.addAttribute("project", project);
		model.addAttribute("risks", risks);
		model.addAttribute("risk", new Risk());
		model.addAttribute("severities", Arrays.asList(RiskSeverity.values()));
		model.addAttribute("probabilities", Arrays.asList(RiskProbability.values()));
		model.addAttribute("statuses", Arrays.asList(RiskStatus.values()));
		model.addAttribute("pageTitle", "リスク一覧");

		return "risks";
	}

	@PostMapping("/risks")
	public String createRisk(@RequestParam("projectId") Long projectId,
			@ModelAttribute Risk risk) {

		Project project = projectRepository.findById(projectId)
				.orElseThrow(() -> new IllegalArgumentException("Project not found"));
		risk.setProject(project);
		riskRepository.save(risk);

		return "redirect:/risks?projectId=" + projectId;
	}
}