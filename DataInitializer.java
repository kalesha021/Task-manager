package com.minijira.taskmanager.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.minijira.taskmanager.entity.Department;
import com.minijira.taskmanager.repository.DepartmentRepository;

@Configuration
public class DataInitializer {

	@Bean
	CommandLineRunner initDepartments(DepartmentRepository departmentRepository) {
		return args -> {

			if (departmentRepository.count() == 0) {

				departmentRepository.save(Department.builder().name("Java").build());

				departmentRepository.save(Department.builder().name("QA").build());

				departmentRepository.save(Department.builder().name("DevOps").build());

				//departmentRepository.save(Department.builder().name("fluter").build());

				System.out.println("Default departments inserted.");
			}
		};
	}
}