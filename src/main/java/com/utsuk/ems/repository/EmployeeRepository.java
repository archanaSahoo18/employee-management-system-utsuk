package com.utsuk.ems.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.utsuk.ems.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	
	Page<Employee> findByDepartmentId(Long departmentId, Pageable pageable);

}
