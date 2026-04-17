package com.example.work_project_spring_boot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.work_project_spring_boot.dao.Employeedao;
import com.example.work_project_spring_boot.dto.Employee;

@Service
public class Service1 {

	@Autowired
	Employeedao employeedao;
	
	public String insert(Employee employee) {
		
		return employeedao.insert(employee); 
	}
	
	public Employee fetchByid(int primaryKey) {
		Optional<Employee> em=employeedao.fetchById(primaryKey);
		if(em.isPresent()) {
			return em.get();
		}else {
			return null;
		}
	}
	
	public Object fetchAll() {
		List<Employee> list=employeedao.fetchAll();
		if(list.isEmpty()) {
			return "not data in the database";
		}else {
			return list;
		}
	}
	
	public String deleteAll() {
		List<Employee> list=employeedao.fetchAll();
		if(list.isEmpty()) {
			return "Empty data ";
		}else {
			employeedao.delete();
			return "data deleted";
		}
		
	}

	public String deleteByid(int pk) {
		
		Optional<Employee>o=employeedao.fetchById(pk);
		if(o.isPresent()) 
		{
			employeedao.deleteBYid(pk);
			return "data removed";
		}else {
		return "data not preent";
		}
	}

	public String update(Employee employee) {
		return employeedao.update(employee);
	}

	public void insertall(List<Employee> list) {
		employeedao.insertEmployees(list);
	}
	
	
//	public Object deleteById(int primaryKey) {
//		Optional<Employee> list1 = employeedao.fetchById(primaryKey);
//		if(list1.isPresent()) {
//			employeedao.delete();
//			return "data with id deleted";
//		}
//	}


}
