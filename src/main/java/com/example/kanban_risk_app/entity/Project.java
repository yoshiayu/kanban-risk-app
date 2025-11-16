package com.example.kanban_risk_app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "projects")
public class Project {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String name;

	private String clientName;

	@Column(length = 2000)
	private String description;

	public Project() {
	}

	public Project(String name, String clientName, String description) {
		this.name = name;
		this.clientName = clientName;
		this.description = description;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getClientName() {
		return clientName;
	}

	public String getDescription() {
		return description;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}