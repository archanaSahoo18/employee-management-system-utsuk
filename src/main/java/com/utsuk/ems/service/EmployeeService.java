package com.utsuk.ems.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.utsuk.ems.dto.EmployeeCreateRequest;
import com.utsuk.ems.entity.Department;
import com.utsuk.ems.entity.Employee;
import com.utsuk.ems.exception.ResourceNotFoundException;
import com.utsuk.ems.repository.DepartmentRepository;
import com.utsuk.ems.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final NotificationProducer notificationProducer;

    public EmployeeService(EmployeeRepository employeeRepository,
                           DepartmentRepository departmentRepository,
                           NotificationProducer notificationProducer) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.notificationProducer = notificationProducer;
    }

    // ✅ NEW METHOD: Create employee using DTO (recommended)
    public Employee createEmployee(EmployeeCreateRequest req) {

        Employee employee = new Employee();
        employee.setFullName(req.getFullName());
        employee.setEmail(req.getEmail());
        employee.setSalary(req.getSalary());
        employee.setJoiningDate(req.getJoiningDate());

        return createEmployee(employee, req.getDepartmentId());
    }

    // ✅ EXISTING METHOD: Create employee using Entity + departmentId (kept so nothing breaks)
    public Employee createEmployee(Employee employee, Long departmentId) {

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not Found"));

        employee.setDepartment(department);

        Employee saved = employeeRepository.save(employee);

        // ✅ RabbitMQ Welcome message
        String message =
                "Welcome " + saved.getFullName() +
                "\nEmployee ID: " + saved.getId() +
                "\nDepartment: " + saved.getDepartment().getName() +
                "\nEmail: " + saved.getEmail();

        notificationProducer.sendNotification(message);

        return saved;
    }

    // ✅ Pagination + sorting + optional department filter
    public Page<Employee> getEmployees(int page, String sortBy, Long departmentId) {

        Pageable pageable = PageRequest.of(page, 10, Sort.by(sortBy));

        if (departmentId != null) {
            return employeeRepository.findByDepartmentId(departmentId, pageable);
        }

        return employeeRepository.findAll(pageable);
    }

    public Employee getEmployee(Long id) {
        return employeeRepository.findById(id)
        		.orElseThrow(() -> new com.utsuk.ems.exception.ResourceNotFoundException("Employee not found"));

    }

    public Employee updateEmployee(Long id, Employee updated) {

        Employee emp = getEmployee(id);

        emp.setFullName(updated.getFullName());
        emp.setEmail(updated.getEmail());
        emp.setSalary(updated.getSalary());
        emp.setJoiningDate(updated.getJoiningDate());

        return employeeRepository.save(emp);
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
    
    public List<Employee> getEmployeesByDepartment(Long departmentId) {

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        return department.getEmployees();
    }
}
