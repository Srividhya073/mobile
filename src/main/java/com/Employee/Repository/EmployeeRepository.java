package com.Employee.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Employee.Entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository <EmployeeEntity, Integer >{
    @Query(value="select e from EmployeeEntity e where e.name=:a1")
	List<EmployeeEntity> getname(@Param("a1") String a1);
    
    @Query(value="select e from EmployeeEntity e where e.age=:a2")
	List<EmployeeEntity> getage(@Param("a2") Integer a2);
    
    @Query(value="select e from EmployeeEntity e where e.role=:a3")
	List<EmployeeEntity> getrole(String a3);
    
    @Query(value="select e from EmployeeEntity e where e.salary=:a4")
	List<EmployeeEntity> getsalary(Integer a4);
}
