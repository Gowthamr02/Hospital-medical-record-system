package com.HospitalRecordSystem.dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.HospitalRecordSystem.dto.ResponseStructure;
import com.HospitalRecordSystem.entity.Appointment;
import com.HospitalRecordSystem.entity.AppointmentStatus;
import com.HospitalRecordSystem.entity.Doctor;
import com.HospitalRecordSystem.entity.Patient;
import com.HospitalRecordSystem.exception.IdNotFoundException;
import com.HospitalRecordSystem.repository.AppointmentRepository;
import com.HospitalRecordSystem.repository.DoctorRepository;
import com.HospitalRecordSystem.repository.PatientRepository;

@Repository
public class AppointmentDao {

	@Autowired
	private AppointmentRepository appointmentRepository;
	
	@Autowired
	private PatientRepository patientRepository;
	
	@Autowired
	private DoctorRepository doctorRepository;
	
	
	
	public Appointment saveAppointment(Appointment appointment) {
		if(appointment.getPatient() == null) {
			throw new IdNotFoundException("Patient Id Must Be Provided");
		}
		
		Integer patId = appointment.getPatient().getPatientId();
		Optional<Patient> opt = patientRepository.findById(patId);
		if(opt.isEmpty()) {
			throw new IdNotFoundException("Patient Not Found");
		}
		
		if(appointment.getDoctor() == null) {
			throw new IdNotFoundException("Doctor Id Must Be Provided");
		}
		Integer docId = appointment.getDoctor().getDoctorId();
		Optional<Doctor> docOpt = doctorRepository.findById(docId);
		if(docOpt.isEmpty()) {
			throw new IdNotFoundException("Doctor Not Found");
		}
		appointment.setPatient(opt.get());
		appointment.setDoctor(docOpt.get());
		  return  appointmentRepository.save(appointment);
	}
	
	public List<Appointment> getAllappointment(){
		return appointmentRepository.findAll();
	}
	
	public Optional<Appointment> getAppointmentById(Integer id) {
		return appointmentRepository.findById(id);
	}
	
	public void deleteAppointment(Integer id) {
		appointmentRepository.deleteById(id);
	}
	
	public List<Appointment> getByStatus(AppointmentStatus status){
		return appointmentRepository.findByStatus(status);
	}
	
	public List<Appointment> getAppointmentByDate(LocalDate date){
		return appointmentRepository.findByAppointmentDate(date);
	}
	
	public List<Appointment>  getAppointmentsByDcoctor(Integer doctorId){
		return appointmentRepository.findByDoctorDoctorId(doctorId);
	}
	
	public List<Appointment> getAppointmentByPatient(Integer patientId){
		return appointmentRepository.findByPatientPatientId(patientId);
	}
}
