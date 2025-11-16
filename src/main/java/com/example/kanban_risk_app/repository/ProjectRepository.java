package com.example.kanban_risk_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.kanban_risk_app.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}