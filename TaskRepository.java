package com.minijira.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.minijira.taskmanager.entity.Task;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
	List<Task> findByUserEmail(String email);
	long countByDepartmentId(Long departmentId);
	List<Task> findByDepartmentId(Long departmentId);
}
