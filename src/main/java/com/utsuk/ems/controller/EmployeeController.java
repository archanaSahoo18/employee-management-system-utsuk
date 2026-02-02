package com.utsuk.ems.controller;

import com.utsuk.ems.dto.EmployeeCreateRequest;
import com.utsuk.ems.entity.Employee;
import com.utsuk.ems.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;
    
    public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	// CREATE employee
    @PostMapping
    public Employee createEmployee(@Valid @RequestBody EmployeeCreateRequest req) {
        return employeeService.createEmployee(req);
    }


    // VIEW employees with pagination, sorting, filtering
    @GetMapping
    public Page<Employee> getEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "fullName") String sortBy,
            @RequestParam(required = false) Long departmentId
    ) {
        return employeeService.getEmployees(page, sortBy, departmentId);
    }

    // VIEW single employee
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id) {
        return employeeService.getEmployee(id);
    }

    // UPDATE employee
    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee
    ) {
        return employeeService.updateEmployee(id, employee);
    }

    // DELETE employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }
}
