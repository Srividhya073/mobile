package com.Employee.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Employee.Dao.EmployeeDao;
import com.Employee.Entity.EmployeeEntity;
import com.Employee.GlobalException.AgenotFound;
import com.Employee.GlobalException.IdnotFound;
import com.Employee.GlobalException.NamenotFound;
import com.Employee.GlobalException.RolenotFound;
import com.Employee.GlobalException.SalarynotFound;
import com.Employee.Service.EmployeeService;

@RestController
@RequestMapping(value="/mob/api")
public class EmployeeController {
	@Autowired
	EmployeeService ms;
	@PostMapping(value="/postvalue")
	public String PostAll(@RequestBody List<EmployeeEntity >a)
	{
		return ms.PostAll(a);
	}
	@GetMapping(value="/getvalue")
	public List<EmployeeEntity >getAll(){
		return ms.getAll();
	}
	@GetMapping(value="/getvalue/{a}")
	public EmployeeEntity get(@PathVariable Integer a)throws IdnotFound{
		return ms.get(a);
	}
	@GetMapping(value ="getname/{a1}")
	public List<EmployeeEntity> getname(@PathVariable String a1)throws NamenotFound{
		return ms.getname(a1);
		
	}
	@GetMapping(value ="getage/{a2}")
	public List<EmployeeEntity> getage(@PathVariable Integer a2)throws AgenotFound{
		return ms.getage(a2);
	}
	@GetMapping(value ="getrole/{a3}")
	public List<EmployeeEntity> getrole(@PathVariable String a3)throws RolenotFound{
		return ms.getrole(a3);
	}
	@GetMapping(value ="getsalary/{a4}")
	public List<EmployeeEntity> getsalary(@PathVariable Integer a4)throws SalarynotFound{
		return ms.getsalary(a4);
	}
}
	