package com.Employee.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Employee.Entity.EmployeeEntity;
import com.Employee.Repository.EmployeeRepository;

@Repository
public class EmployeeDao {
	@Autowired
	EmployeeRepository mr;
	public String PostAll(List<EmployeeEntity >a) {
	mr.saveAll(a);
	return "Saved Successfully";
	}
	public List<EmployeeEntity> getAll() {
		return mr.findAll();
	}
	public EmployeeEntity get(Integer a) {
		return mr.findById(a).orElse(null);
	}
	public List<EmployeeEntity >getname(String a1) {
		return mr.getname(a1);
	}
	public List<EmployeeEntity >getage(Integer a2) {
		return mr.getage(a2);
	}
	public List<EmployeeEntity >getrole(String a3) {
		return mr.getrole(a3);
	}
	public List<EmployeeEntity >getsalary(Integer a4) {
		return mr.getsalary(a4);
	}
}
	
