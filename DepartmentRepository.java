package com.minijira.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.minijira.taskmanager.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}