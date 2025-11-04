package com.Employee.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.Employee.Dao.EmployeeDao;
import com.Employee.Entity.EmployeeEntity;
import com.Employee.GlobalException.AgenotFound;
import com.Employee.GlobalException.IdnotFound;
import com.Employee.GlobalException.NamenotFound;
import com.Employee.GlobalException.RolenotFound;
import com.Employee.GlobalException.SalarynotFound;

@Service
public class EmployeeService {
	@Autowired
	EmployeeDao md;
	public String PostAll(List<EmployeeEntity >a)
	{
		return md.PostAll(a);
	}
	@GetMapping(value="/getvalue")
	public List<EmployeeEntity >getAll()
	{
		return md.getAll();
	}
	public EmployeeEntity get(Integer a) {
		return md.get(a);
	}
	public EmployeeEntity get(int a)throws IdnotFound{
		if(md.get(a)==null) {
			throw new IdnotFound("Not Found");
		}
		else
		{
			return md.get(a);
		}
	}
	public List<EmployeeEntity> getname(String a1)throws NamenotFound {
		if(md.getname(a1)==null || md.getname(a1).isEmpty()){
			throw new NamenotFound("not Found");
		}
		else
		{
			return md.getname(a1);
		}
		
	}
	public List<EmployeeEntity> getage(Integer a2)throws AgenotFound {
		if(md.getage(a2)==null) {
			throw new AgenotFound("not Found");
		}
		else
		{
			return md.getage(a2);
		}
	}
	public List<EmployeeEntity> getrole(String a3)throws RolenotFound {
		if(md.getrole(a3)==null) {
			throw new RolenotFound("not Found");
		}
		else
		{
			return md.getrole(a3);
		}
	}
	public List<EmployeeEntity> getsalary(Integer a4)throws SalarynotFound {
		if(md.getsalary(a4)==null) {
			throw new SalarynotFound("not Found");
		}
		else
		{
			return md.getsalary(a4);
		}
	}
}


			
		
			


