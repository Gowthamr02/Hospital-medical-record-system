package com.HospitalRecordSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.HospitalRecordSystem.dto.ResponseStructure;
import com.HospitalRecordSystem.entity.MedicalRecord;
import com.HospitalRecordSystem.service.MedicalRecordService;

@RestController
@RequestMapping("/api/medicalrecord")
public class MedicalRecordController {
	
	@Autowired
	private MedicalRecordService medicalRecordService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<MedicalRecord>> saveMedicalRecord(@RequestBody  MedicalRecord medicalRecord){
		return medicalRecordService.saveMedicaRecord(medicalRecord);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getAllMwedicalRecords(){
		return medicalRecordService.getAllMedicalRecords();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<MedicalRecord>> getMedicalRecordById(@PathVariable Integer id){
		return medicalRecordService.getMedicalRecordById(id);
	}
	
	@GetMapping("patient/{patientId}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordByPatient(@PathVariable  Integer patientId){
		return medicalRecordService.getMedicalRecordByPatient(patientId);
	}
	
	@GetMapping("doctor/{doctorId}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordByDoctor(@PathVariable Integer doctorId){
		return medicalRecordService.getMediicalByDoctor(doctorId);
	}
	
	@GetMapping("appointment/{appointmentId}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordsByAppointmnet(@PathVariable Integer appointmentId){
		return medicalRecordService.getMedicalRecordsByAppointment(appointmentId);
	}
}
