package com.utsuk.ems.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.utsuk.ems.entity.Department;


public interface DepartmentRepository extends JpaRepository<Department,Long>{

}
