package com.HospitalRecordSystem.service;

import java.lang.foreign.Linker.Option;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.HospitalRecordSystem.dao.PatientDao;
import com.HospitalRecordSystem.dto.ResponseStructure;
import com.HospitalRecordSystem.entity.Patient;
import com.HospitalRecordSystem.exception.IdNotFoundException;
import com.HospitalRecordSystem.repository.PatientRepository;

@Service
public class Patientservice {

	@Autowired
	private PatientDao patientDao;
	
	public ResponseEntity<ResponseStructure<Patient>> savePatient(Patient patient){
		ResponseStructure<Patient> response = new ResponseStructure<Patient>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Patient Record Saved");
		response.setData(patientDao.savePatient(patient));
		return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Patient>>> getAllPatients(){
		ResponseStructure<List<Patient>> response = new ResponseStructure<List<Patient>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All Patient Records");
		response.setData(patientDao.getAllPatients());
		return new ResponseEntity<ResponseStructure<List<Patient>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Patient>>  getPatientById(Integer id){
		Optional<Patient> opt = patientDao.getPatientById(id);
		if(opt.isPresent()) {
			ResponseStructure<Patient> response = new ResponseStructure<Patient>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("This Is The Patient Record");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Record Not Found since Id Is Invalid");
		}
	}
	public ResponseEntity<ResponseStructure<Patient>> findByPhoneNumber(Long phoneNumber){
		Optional<Patient> opt = patientDao.findByPhoneNumber(phoneNumber);
		if(opt.isPresent()) {
			ResponseStructure<Patient> response = new ResponseStructure<Patient>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("This Is The Patient Record");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Record Not Found Since Id Is Invalid");
		}
	}
	
	public ResponseEntity<ResponseStructure<Patient>> updatePatient(Patient patient){
		if(patient.getPatientId() == null) {
			throw new IdNotFoundException("Patient Id Must Be Provide To Update The Record");
		}
		Optional<Patient> opt = patientDao.getPatientById(patient.getPatientId());
		if(opt.isPresent()) {
			ResponseStructure<Patient> response = new ResponseStructure<Patient>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Patient Record Updated Successfully");
			response.setData(patientDao.savePatient(patient));
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException(" Record Not Found Since Id Is Invalid");
		}
	}
	
	public ResponseEntity<ResponseStructure<Patient>> deletePatient(Integer id){
		Optional<Patient> opt = patientDao.getPatientById(id);
		if(opt.isPresent()) {
			patientDao.deletePatient(id);
			ResponseStructure<Patient> response = new ResponseStructure<Patient>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Patient Record Deleted Successfully");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Record Not Found Since Id Is Invalid");
		}
	}
	
	
	public ResponseEntity<ResponseStructure<Patient>> getPatientByAppointment(Integer appointmentId){
		Patient patient = patientDao.getdPatientByAppointment(appointmentId);
		if(patient == null) {
			throw new IdNotFoundException("PAtient Record Not Found");
		}
		ResponseStructure<Patient> response  = new ResponseStructure<Patient>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Patient Record Found");
		response.setData(patient);
		
		return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Patient>> getPatientByMedicalRecord(Integer recordId){
	Patient patient = patientDao.getPatientByMedicalRecord(recordId);
	if(patient == null) {
		throw new IdNotFoundException("Patient Record Not Found");
	}
	ResponseStructure<Patient> response = new ResponseStructure<Patient>();
	response.setStatusCode(HttpStatus.OK.value());
	response.setMessage("Patient Record Found Successfully ");
	response.setData(patient);
	return new ResponseEntity<ResponseStructure<Patient>>(response,HttpStatus.OK);
	}
	
	
	public ResponseEntity<ResponseStructure<List<Patient>>> getPatientByAgeGreaterThan(Integer age){
		List<Patient> patients = patientDao.getPatientByAgeGreaterThan(age);
		
		if(patients.isEmpty()) {
			throw new IdNotFoundException("No Patients Found");
		}
		ResponseStructure<List<Patient>> response = new ResponseStructure<List<Patient>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Patients Found");
		response.setData(patients);
		return new ResponseEntity<ResponseStructure<List<Patient>>>(response,HttpStatus.OK);
	}
	
}
