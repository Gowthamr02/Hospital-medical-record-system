package com.HospitalRecordSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Repository;

import com.HospitalRecordSystem.entity.Department;
import com.HospitalRecordSystem.entity.Doctor;
import com.HospitalRecordSystem.exception.IdNotFoundException;
import com.HospitalRecordSystem.repository.DepartmentRepository;
import com.HospitalRecordSystem.repository.DoctorRepository;
@Repository
public class DoctorDao {
	@Autowired
	private DoctorRepository doctorRepository;
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	public  Doctor saveDoctor(Doctor doctor) {
		
		  if(doctor.getDepartment() == null ) {
			  throw new IdNotFoundException("Department Id Must Be Provided");
		  }
		  
		  Integer deptId = doctor.getDepartment().getDepartmentId();
		  
		  Optional<Department> opt = departmentRepository.findById(deptId);
		  if(opt.isPresent()) {
			  doctor.setDepartment(opt.get());
			  return doctorRepository.save(doctor);
		  }
		  else {
			  throw new IdNotFoundException("Department Not Found");
		  }
				
	}
	
	public List<Doctor> getAllDoctors(){
		return doctorRepository.findAll();
	}
	
	public Optional<Doctor> getDoctorById(Integer id){
		return doctorRepository.findById(id);
	}
	
	public List<Doctor> getBySpecifiaction(String specification){
		return doctorRepository.findBySpecification(specification);
	}
	
	public List<Doctor> getByDepartmentName(String departmentName ){
		return doctorRepository.findByDepartment_DepartmentName(departmentName);
	}
	
	public List<Doctor> getByAvailability(String availableDay){
		return doctorRepository.findByAvailableDays(availableDay);
		
	}
	
	public void deleteDoctor(Integer id) {
		 doctorRepository.deleteById(id);
	}
	
	public List<Doctor> findDoctorByPatient(Integer id){
		return doctorRepository.findDoctorsByPatientId(id);
	}
	
	public Doctor findDoctorByAppointment(Integer appointmentId) {
		return doctorRepository.findDoctorByAppointmentId(appointmentId);
	}
}
