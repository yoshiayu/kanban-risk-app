package com.example.kanban_risk_app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "risks")
public class Risk {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "project_id")
	private Project project;

	@Column(nullable = false)
	private String title;

	@Column(length = 2000)
	private String description;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private RiskSeverity severity;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private RiskProbability probability;

	@Column(length = 2000)
	private String mitigation;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private RiskStatus status = RiskStatus.OPEN;

	public Risk() {
	}

	public Long getId() {
		return id;
	}

	public Project getProject() {
		return project;
	}

	public String getTitle() {
		return title;
	}

	public String getDescription() {
		return description;
	}

	public RiskSeverity getSeverity() {
		return severity;
	}

	public RiskProbability getProbability() {
		return probability;
	}

	public String getMitigation() {
		return mitigation;
	}

	public RiskStatus getStatus() {
		return status;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setProject(Project project) {
		this.project = project;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setSeverity(RiskSeverity severity) {
		this.severity = severity;
	}

	public void setProbability(RiskProbability probability) {
		this.probability = probability;
	}

	public void setMitigation(String mitigation) {
		this.mitigation = mitigation;
	}

	public void setStatus(RiskStatus status) {
		this.status = status;
	}
}