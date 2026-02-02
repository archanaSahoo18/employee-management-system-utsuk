package com.utsuk.ems.controller;

import com.utsuk.ems.dto.DepartmentCreateRequest;
import com.utsuk.ems.entity.Department;
import com.utsuk.ems.entity.Employee;
import com.utsuk.ems.service.DepartmentService;
import com.utsuk.ems.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;
    private final EmployeeService employeeService;
    
  

	public DepartmentController(DepartmentService departmentService, EmployeeService employeeService) {
		this.departmentService = departmentService;
		this.employeeService = employeeService;
	}

	// Create department
    @PostMapping
    public Department create(@Valid @RequestBody DepartmentCreateRequest req) {
        Department d = new Department();
        d.setName(req.getName());
        d.setLocation(req.getLocation());
        return departmentService.createDepartment(d);
    }

    // Get all departments
    @GetMapping
    public List<Department> getAll() {
        return departmentService.getAllDepartments();
    }

    // Get department by id
    @GetMapping("/{id}")
    public Department getById(@PathVariable Long id) {
        return departmentService.getDepartment(id);
    }
    
    @GetMapping("/{id}/employees")
    public List<Employee> getDepartmentEmployees(@PathVariable Long id) {
        return employeeService.getEmployeesByDepartment(id);
    }

}
