package com.example.work_project_spring_boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.work_project_spring_boot.dto.Employee;

public interface MyRepository1 extends JpaRepository<Employee, Integer> {

}
