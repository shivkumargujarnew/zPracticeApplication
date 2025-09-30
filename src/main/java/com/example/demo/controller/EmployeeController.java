package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
@RestController
@RequestMapping("/emp")
public class EmployeeController {
      @Autowired
	 private EmployeeService employeeService;
	
	 @PostMapping
	    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee emp) {
	        Employee saved = employeeService.saveEmp(emp);
	        return new ResponseEntity<>(saved, HttpStatus.CREATED);
	    }

	    // UPDATE Employee
	    @PutMapping("/{id}")
	    public ResponseEntity<Employee> updateEmployee(@PathVariable Integer id,
	                                                   @RequestBody Employee emp) {
	        Employee updated = employeeService.updateEmp(id, emp);
	        return ResponseEntity.ok(updated);
	    }

	    // GET Employee by ID
	    @GetMapping("/{id}")
	    public ResponseEntity<Employee> getEmployee(@PathVariable Integer id) {
	        Employee emp = employeeService.getEmp(id);
	        return ResponseEntity.ok(emp);
	    }

	    // GET All Employees
	    @GetMapping
	    public ResponseEntity<List<Employee>> getAllEmployees() {
	        List<Employee> employees = employeeService.getAllEmp();
	        return ResponseEntity.ok(employees);
	    }
	    
	 // GET Employees with Pagination
	    @GetMapping("/page")
	    public ResponseEntity<List<Employee>> getEmployeesWithPagination(
	            @RequestParam(defaultValue = "0") int no,
	            @RequestParam(defaultValue = "10") int last) {

	        List<Employee> employees = employeeService.getAllEmpusingPagination(no, last);
	        return ResponseEntity.ok(employees);
	    }
	
}
