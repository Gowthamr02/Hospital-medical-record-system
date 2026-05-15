package com.HospitalRecordSystem.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.HospitalRecordSystem.entity.Department;
import com.HospitalRecordSystem.repository.DepartmentRepository;
import com.HospitalRecordSystem.repository.DoctorRepository;
@Repository
public class DepartmentDao {
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	
	public Department saveDepartment (Department department) {
		return departmentRepository.save(department);
	}
	
	
	public Optional<Department> getDepartmentById(Integer id){
		return departmentRepository.findById(id);
	}
	
	public void deleteDepartment(Integer id) {
		 departmentRepository.deleteById(id);
	}
	
	public Optional<Department> findByDepartmentName(String DepartmentName){
		return departmentRepository.findByDepartmentName(DepartmentName);
	}
	
		

}
