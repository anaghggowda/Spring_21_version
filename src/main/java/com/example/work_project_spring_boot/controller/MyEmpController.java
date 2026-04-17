package com.example.work_project_spring_boot.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.work_project_spring_boot.dto.Employee;
import com.example.work_project_spring_boot.service.Service1;

@RestController
@RequestMapping("/api/Employees")
public class MyEmpController {
	
	@Autowired
	Service1 service;
	
	@PostMapping
	public String insert(@RequestBody Employee employee) {
		return service.insert(employee);
	}
	@GetMapping("/id")
	public Employee fetchbyId(int primaryKey) {
		return service.fetchByid(primaryKey);
	}
	@GetMapping
	public Object fetchAll(){
		return service.fetchAll();
	}
	
	@DeleteMapping
	public String deleteAll() {
		return service.deleteAll();
	}
	
	@DeleteMapping("/id")
	public String deleteById(int pk) {
		return service.deleteByid(pk);
	}
	@PutMapping
	public String update(@RequestBody Employee employee) {
		return service.update(employee);
		
	}
	@PostMapping("/all")
	public void insertEmployees(@RequestBody List<Employee> list) {
		 service.insertall(list);
	}	
	

}
