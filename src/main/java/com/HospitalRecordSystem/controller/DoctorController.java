package com.HospitalRecordSystem.controller;

import java.util.List;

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
import com.HospitalRecordSystem.entity.Doctor;
import com.HospitalRecordSystem.service.DoctorService;
@RestController
@RequestMapping("/api/doctor")
public class DoctorController {
	
	@Autowired
	private DoctorService doctorService;
	
	@PostMapping
    public ResponseEntity<ResponseStructure<Doctor>> saveDoctor(@RequestBody Doctor doctor) {
        return doctorService.saveDoctor(doctor);
    }
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Doctor>>> getAllDoctors(){
		return doctorService.getAllDoctors();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorById(@PathVariable Integer id){
		return doctorService.getDoctorById(id);
	}
	
	@GetMapping("/specification/{specification}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getBySpecification(@PathVariable String specification){
		return doctorService.getBySpecification(specification);
	}
	
	@GetMapping("departmentName/{departmentName}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getByDepartmentName(@PathVariable  String departmentName){
		return doctorService.getByDepartmentName(departmentName);
	}
	
	@GetMapping("/availability/{availableDay}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getByAvailability(@PathVariable String availableDay){
		return doctorService.getByAvailability(availableDay);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctor(@RequestBody Doctor doctor){
		return doctorService.updateDoctor(doctor);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Doctor>> deleteDoctor( @PathVariable Integer id){
		return doctorService.deleteDoctor(id);
	}
	
	@GetMapping("patient/{patientId}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> getDoctorByPatient(@PathVariable Integer patientId){
		return doctorService.getDoctorByPatient(patientId);
	}
	
	@GetMapping("/appointment/{appointmentId}")
	public ResponseEntity<ResponseStructure<Doctor>> getDoctorByAppointment(@PathVariable Integer appointmentId ){
		return doctorService.getDoctorByappointment(appointmentId);
	}
}
