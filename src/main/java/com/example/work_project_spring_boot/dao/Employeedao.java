package com.example.work_project_spring_boot.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.work_project_spring_boot.dto.Employee;
import com.example.work_project_spring_boot.repository.MyRepository1;

@Repository
public class Employeedao {

	
	@Autowired

	MyRepository1 myrep;
	
	public String insert(Employee employee) {
		myrep.save(employee);
		return "data inserted";
	}

	public Optional<Employee> fetchById(int primaryKey) {
		 Optional<Employee> e=myrep.findById(primaryKey);
		 return e;
	}

	public List<Employee> fetchAll() {
	List<Employee> list=myrep.findAll();
	return list;
	}

	public void delete() {
		myrep.deleteAll();
	}

	public void deleteBYid(int pk) {
	myrep.deleteById(pk);
		
	}

	public String update(Employee employee) {
		myrep.save(employee);
		return "value updated";
	}

	public void insertEmployees(List<Employee> list) {
		// TODO Auto-generated method stub
		myrep.saveAll(list);
	}
	
	

}
