package com.HospitalRecordSystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HospitalRecordSystem.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
	
	Optional<Department> findByDepartmentName(String departmentName);

}
