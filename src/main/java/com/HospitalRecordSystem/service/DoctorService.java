package com.HospitalRecordSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.HospitalRecordSystem.dao.DoctorDao;
import com.HospitalRecordSystem.dto.ResponseStructure;
import com.HospitalRecordSystem.entity.Doctor;
import com.HospitalRecordSystem.exception.IdNotFoundException;
@Service
public class DoctorService {
	
	@Autowired
	private DoctorDao doctorDao;
	
	public ResponseEntity<ResponseStructure<Doctor>> saveDoctor(Doctor doctor){
		
		ResponseStructure<Doctor> response = new ResponseStructure<Doctor>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Doctor Record Created");
		response.setData(doctorDao.saveDoctor(doctor));
		
		return new ResponseEntity<ResponseStructure<Doctor>>(response,HttpStatus.CREATED);
	}
	
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> getAllDoctors(){
		ResponseStructure<List<Doctor>> response = new ResponseStructure<List<Doctor>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All Doctor Records");
		response.setData(doctorDao.getAllDoctors());
		
		return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.OK);
		
	}
	
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorById(Integer id){
		Optional<Doctor> opt = doctorDao.getDoctorById(id);
		if(opt.isPresent()) {
			ResponseStructure<Doctor> response = new ResponseStructure<Doctor>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("This is The Doctor Record");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Doctor>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Record Not Found Since Id Is Invalid");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> getBySpecification (String specification){
		List<Doctor> doctor = doctorDao.getBySpecifiaction(specification);
		if(doctor.isEmpty()) {
			throw new IdNotFoundException("NO Doctor Records Found With specification :" + specification );
		}
		else {
		ResponseStructure<List<Doctor>> response = new ResponseStructure<List<Doctor>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Doctor Records found with"+specification);
		response.setData(doctor);
		return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.OK);
		} 
	}
	
	public ResponseEntity<ResponseStructure<List<Doctor>>> getByDepartmentName(String departmentName){
		List<Doctor> doctor = doctorDao.getByDepartmentName(departmentName);
		if(doctor.isEmpty()) {
			throw new IdNotFoundException("No Doctor Records Found With DepartName:"+departmentName);
		}
		else {
			ResponseStructure<List<Doctor>> response = new ResponseStructure<List<Doctor>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor Records Found in "+departmentName);
			response.setData(doctor);
			return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.OK);
		}
	}
	public ResponseEntity<ResponseStructure<List<Doctor>>> getByAvailability(String availableDay){
		List<Doctor> doctor = doctorDao.getByAvailability(availableDay);
		if(doctor.isEmpty()) {
			throw new IdNotFoundException("No Doctors Available on the day"+availableDay);
		}
		else {
			ResponseStructure<List<Doctor>> response = new ResponseStructure<List<Doctor>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctors present on the"+ availableDay);
			response.setData(doctor);
			return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.OK);
		}
	}
	
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctor(Doctor doctor){
		if(doctor.getDoctorId() == null) {
			throw new IdNotFoundException("Id Must Be Provide To Update Doctor Record");
		}
		Optional<Doctor> opt = doctorDao.getDoctorById(doctor.getDoctorId());
		if(opt.isPresent()) {
			ResponseStructure<Doctor> response = new ResponseStructure<Doctor>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor Record Updated Successfully");
			response.setData(doctorDao.saveDoctor(doctor));
			return new ResponseEntity<ResponseStructure<Doctor>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Record Not Found Since Id Is Invalid");
		}
	}
	
	public ResponseEntity<ResponseStructure<Doctor>> deleteDoctor(Integer id){
		Optional<Doctor> opt = doctorDao.getDoctorById(id);
		if(opt.isPresent()) {
			doctorDao.deleteDoctor(id);
			ResponseStructure<Doctor> response = new ResponseStructure<Doctor>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor Record Deleted Successfully");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Doctor>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Record Is Not Available Since Id Is Invalid");
		}
		
	}
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorByPatient(Integer id){
		List<Doctor> doctor = doctorDao.findDoctorByPatient(id);
		if(doctor.isEmpty()) {
			throw new IdNotFoundException("No Doctor Found For This Patient");
		}
		ResponseStructure<List<Doctor>> response = new ResponseStructure<List<Doctor>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Doctor Record Founded");
		response.setData(doctor);
		return new ResponseEntity<ResponseStructure<List<Doctor>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorByappointment(Integer appointmentId){
		Doctor doctor = doctorDao.findDoctorByAppointment(appointmentId);
		
		if(doctor != null) {
			ResponseStructure<Doctor> response = new ResponseStructure<Doctor>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Doctor Record Founded Successfully");
			response.setData(doctor);
			return new ResponseEntity<ResponseStructure<Doctor>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Doctor Record Not Found");
		}
	}
	
	}
