package com.example.employeemanagement.config;

import com.example.employeemanagement.model.Department;
import com.example.employeemanagement.repository.DepartmentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedDepartments(DepartmentRepository departmentRepository) {
        return args -> {
            if (departmentRepository.count() == 0) {
                departmentRepository.saveAll(List.of(
                    new Department("Engineering", "Pune"),
                    new Department("AI & Automation", "Pune"),
                    new Department("Human Resources", "Thane"),
                    new Department("Operations", "Mumbai"),
                    new Department("Finance", "Mumbai")
                ));
            }
        };
    }
}