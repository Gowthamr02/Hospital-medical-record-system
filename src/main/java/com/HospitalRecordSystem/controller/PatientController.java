package com.HospitalRecordSystem.controller;

import java.util.List;
import java.util.Optional;

import org.apache.catalina.connector.Response;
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
import com.HospitalRecordSystem.entity.Patient;
import com.HospitalRecordSystem.service.Patientservice;

@RestController
@RequestMapping("/api/patient")
public class PatientController {

	@Autowired
	private Patientservice patientservice;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Patient>> savePatient(@RequestBody  Patient patient){
		return patientservice.savePatient(patient);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Patient>>> getAllPatients(){
		return patientservice.getAllPatients();
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Patient>> getPatientById(@PathVariable Integer id){
		return patientservice.getPatientById(id);
	}
	
	@GetMapping("/phone/{phoneNumber}")
	public ResponseEntity<ResponseStructure<Patient>> findByPhoneNumber(@PathVariable Long phoneNumber){
		return patientservice.findByPhoneNumber(phoneNumber);
	}
	@PutMapping
	public ResponseEntity<ResponseStructure<Patient>> updatePatient(@RequestBody Patient patient){
		return patientservice.updatePatient(patient);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Patient>> deletePatient(@PathVariable   Integer id){
		return patientservice.deletePatient(id);
	}
	
	@GetMapping("appointment/{appointmentId}")
	public ResponseEntity<ResponseStructure<Patient>> getPatientByAppointment(@PathVariable Integer appointmentId){
		return patientservice.getPatientByAppointment(appointmentId);
	}
	
	@GetMapping("/medicalrecord/{recordId}")
	public ResponseEntity<ResponseStructure<Patient>> getPatientByMedicalRecord(@PathVariable Integer recordId){
		return patientservice.getPatientByMedicalRecord(recordId);
	}
	
	@GetMapping("age/{age}")
	public ResponseEntity<ResponseStructure<List<Patient>>> getPatientByAgeGreaterThan(@PathVariable Integer age){
		return patientservice.getPatientByAgeGreaterThan(age);
	}
	
}
