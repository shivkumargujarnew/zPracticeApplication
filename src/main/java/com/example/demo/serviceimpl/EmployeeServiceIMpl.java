package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.exceptionInfo.ResourSeNotFoundException;
import com.example.demo.repository.EmployeeRepo;
import com.example.demo.service.EmployeeService;
@Service
public class EmployeeServiceIMpl implements EmployeeService {
     @Autowired
	 private EmployeeRepo repo;
	
	
	@Override
	public Employee saveEmp(Employee emp) {
		 
		return  repo.save(emp);
	}

	@Override
	public Employee updateEmp(Integer id, Employee emp) {
	   
		              Employee e=repo.findById(id).orElseThrow(()->new ResourSeNotFoundException("resouer snot found"));
		
		                 
		return e;
	}

	@Override
	public Employee getEmp(Integer id) {
		  Employee rt=repo.findById(id).orElseThrow(()->new ResourSeNotFoundException("not fy"));
		return rt;
	}

	@Override
	public List<Employee> getAllEmp() {
	
		return repo.findAll();
	}

	@Override
	public List<Employee> getAllEmpusingPagination(int no,int last) {
	
		PageRequest request=PageRequest.of(no,last);
		
		  return repo.findAll(request).getContent();
		
		
	}

}
