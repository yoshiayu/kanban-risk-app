package com.example.kanban_risk_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.kanban_risk_app.entity.Project;
import com.example.kanban_risk_app.entity.Task;
import com.example.kanban_risk_app.entity.TaskStatus;

public interface TaskRepository extends JpaRepository<Task, Long> {

	List<Task> findByProject(Project project);

	List<Task> findByProjectAndStatus(Project project, TaskStatus status);
}