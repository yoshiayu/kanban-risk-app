package com.example.kanban_risk_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.kanban_risk_app.entity.Project;
import com.example.kanban_risk_app.entity.Risk;

public interface RiskRepository extends JpaRepository<Risk, Long> {

	List<Risk> findByProject(Project project);
}