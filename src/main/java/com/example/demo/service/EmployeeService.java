package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Employee;

public interface  EmployeeService {

	  Employee saveEmp(Employee emp);
	  
	  Employee updateEmp(Integer id ,Employee emp);
	  
	  Employee getEmp(Integer id);
	  
	  
	  List<Employee> getAllEmp();
	  
	  List<Employee> getAllEmpusingPagination(int no,int last);
	  
}
