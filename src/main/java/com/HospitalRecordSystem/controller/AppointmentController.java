package com.HospitalRecordSystem.controller;

import java.time.LocalDate;
import java.util.List;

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
import com.HospitalRecordSystem.entity.Appointment;
import com.HospitalRecordSystem.entity.AppointmentStatus;
import com.HospitalRecordSystem.entity.Patient;
import com.HospitalRecordSystem.service.AppointmentService;

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {

	@Autowired
	private AppointmentService appointmentService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Appointment>> saveAppoinment( @RequestBody Appointment appointment){
		return appointmentService.saveAppointment(appointment);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAllAppointment(){
		return appointmentService.getAllAppointment();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Appointment>> getAppointmentById(@PathVariable Integer id){
		return appointmentService.getAppointmentById(id);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Appointment>>  deleteAppointment(@PathVariable  Integer id){
		return appointmentService.deleteAppointment(id);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Appointment>> updateAppointment(@RequestBody  Appointment appointment){
		return appointmentService.updateAppointment(appointment);
	}
	
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> getByStatus(@PathVariable   AppointmentStatus status){
		return appointmentService.getByStatus(status);
	}
	
	@GetMapping("date/{date}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmnetByDate(@PathVariable LocalDate date){
		return appointmentService.getAppointmentByDate(date);
	}
	
	@GetMapping("/doctor/{doctorId}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentByDoctor(@PathVariable Integer doctorId){
		return appointmentService.getAppointmentByDoctor(doctorId);
	}
	
	@GetMapping("patient/{patientId}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmnetByPatient(@PathVariable Integer patientId){
		return appointmentService.getAppointmentBYPatient(patientId);
	}
	
}
