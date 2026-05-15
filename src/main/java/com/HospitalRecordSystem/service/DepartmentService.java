package com.HospitalRecordSystem.service;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.HospitalRecordSystem.dao.DepartmentDao;
import com.HospitalRecordSystem.dto.ResponseStructure;
import com.HospitalRecordSystem.entity.Department;
import com.HospitalRecordSystem.exception.IdNotFoundException;
@Service
public class DepartmentService {
	
	@Autowired
	private DepartmentDao departmentDao;

	public ResponseEntity<ResponseStructure<Department>> saveDepartment(Department department){
		ResponseStructure<Department> response = new ResponseStructure<Department>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Department Saved");
		response.setData(departmentDao.saveDepartment(department));
		return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<Department>> getDepartmentById(Integer id){
		Optional<Department> opt = departmentDao.getDepartmentById(id);
		if(opt.isPresent()) {
			ResponseStructure<Department> response = new ResponseStructure<Department>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("This Is The Department Record  ");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Department record is Not Found Since Id Is Invalid");
		}
	}
	
	public ResponseEntity<ResponseStructure<Department>> updateDepartment(Department department){
		if(department.getDepartmentId() == null) {
			throw new IdNotFoundException("Id must be provided to update the record");
		}
		Optional<Department> opt = departmentDao.getDepartmentById(department.getDepartmentId());
		if(opt.isPresent()){
			ResponseStructure<Department>  response = new ResponseStructure<Department>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Department Record Updated Successfully");
			response.setData(departmentDao.saveDepartment(department));
			return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Record Not Found Since Id Is invalid");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<Department>> deleteDepartment(Integer id){
		Optional<Department> opt = departmentDao.getDepartmentById(id);
		if(opt.isPresent()) {
			departmentDao.deleteDepartment(id);
			ResponseStructure<Department> response = new ResponseStructure<Department>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Department Record Deleted successfully");
			return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Record Is Not Found Since Id Is Invalid");
		}
	}
	
	public ResponseEntity<ResponseStructure<Department>> getByDepartmentName(String departmentName){
		Optional<Department> opt = departmentDao.findByDepartmentName(departmentName);
		if(opt.isPresent()) {
			ResponseStructure<Department> response = new ResponseStructure<Department>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Department Record Found");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Department>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Department Not Found");
		}
	}
	
	
}
