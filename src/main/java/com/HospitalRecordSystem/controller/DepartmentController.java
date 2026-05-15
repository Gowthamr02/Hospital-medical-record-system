package com.HospitalRecordSystem.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.HospitalRecordSystem.dto.ResponseStructure;
import com.HospitalRecordSystem.entity.Department;
import com.HospitalRecordSystem.service.DepartmentService;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

	@Autowired
	private DepartmentService departmentService;
	
	
	@PostMapping
    public ResponseEntity<ResponseStructure<Department>> saveDepartment(@RequestBody Department department) {
        return departmentService.saveDepartment(department);
    }
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Department>> getDepartmentById(@PathVariable Integer id){
		return departmentService.getDepartmentById(id);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Department>> updateDepartment(@RequestBody Department department){
		return departmentService.updateDepartment(department);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Department>> deleteDepartment(@PathVariable Integer id){
		return departmentService.deleteDepartment(id);
	}
	@GetMapping("/name/{departmentName}")
	public ResponseEntity<ResponseStructure<Department>> getByDepartmentName(@PathVariable String departmentName){
		return departmentService.getByDepartmentName(departmentName);
	}
	
}
