package com.HospitalRecordSystem.dao;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.HospitalRecordSystem.entity.Patient;
import com.HospitalRecordSystem.repository.PatientRepository;

@Repository
public class PatientDao {

	@Autowired
	private PatientRepository patientRepository;
	
	public Patient savePatient(Patient patient) {
		return patientRepository.save(patient);
	}
	
	public List<Patient> getAllPatients(){
		return patientRepository.findAll();
	}
	
	public Optional<Patient> getPatientById(Integer id){
		return patientRepository.findById(id);
	}
	
	public Optional<Patient> findByPhoneNumber(Long phoneNumber){
		return patientRepository.findByPhoneNumber(phoneNumber);
	}
	
	public void deletePatient(Integer id) {
		 patientRepository.deleteById(id);
	}
	
	public Patient getdPatientByAppointment(Integer appointmentId) {
		return patientRepository.findPatientByAppointmentId(appointmentId);
	}
	
	public Patient getPatientByMedicalRecord(Integer recordId) {
		return patientRepository.findPatientByMedicalRecordId(recordId);
	}
	public List<Patient> getPatientByAgeGreaterThan(Integer age){
		return patientRepository.findByAgeGreaterThan(age);
	}
}
