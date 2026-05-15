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
import com.HospitalRecordSystem.entity.Prescription;
import com.HospitalRecordSystem.service.PrescriptionService;

@RestController
@RequestMapping("/api/prescription")
public class PrescriptionController {
	@Autowired
	private PrescriptionService prescriptionService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Prescription>> savePrescription(@RequestBody  Prescription prescription){
		
		return prescriptionService.savePrescription(prescription);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Prescription>>> getAllPrescriptions(){
		return prescriptionService.getAllPrescriptions();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriiptionById(@PathVariable   Integer id){
		return prescriptionService.getPrescrciptionById(id);
		
	}
	
	@GetMapping("medicalrecord/{recordId}")
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionByMedicalRecord(@PathVariable Integer recordId){
		return prescriptionService.getPrescriptionByMedicalRecord(recordId);
	}
	
	@GetMapping("patient/{patientId}")
	public ResponseEntity<ResponseStructure<List<Prescription>>> getPrescritionByPatient(@PathVariable Integer patientId){
		return prescriptionService.getPrescriptionByPatient(patientId);
	}
}
