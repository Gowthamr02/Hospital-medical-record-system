package com.HospitalRecordSystem.dao;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.HospitalRecordSystem.dto.ResponseStructure;
import com.HospitalRecordSystem.entity.Appointment;
import com.HospitalRecordSystem.entity.MedicalRecord;
import com.HospitalRecordSystem.entity.Patient;
import com.HospitalRecordSystem.exception.IdNotFoundException;
import com.HospitalRecordSystem.repository.MedicalRecordRepository;
import com.HospitalRecordSystem.repository.PatientRepository;

@Repository
public class MedicalRecordDao {

	@Autowired
	private MedicalRecordRepository medicalRecordRepository;
	
	@Autowired
	private PatientRepository patientRepository;
	
	public MedicalRecord saveMedicalRecord(MedicalRecord medicalRecord) {
		if(medicalRecord.getPatient() == null) {
			throw new IdNotFoundException("Patient Id Must Be Provided");
		}
		
		Integer pId = medicalRecord.getPatient().getPatientId();
		
		Optional<Patient> opt = patientRepository.findById(pId);
		if(opt.isPresent()) {
			medicalRecord.setPatient(opt.get());
			return medicalRecordRepository.save(medicalRecord);
		}
		else {
			throw new IdNotFoundException("Patient Not Found");
		}
	}
	
	public List<MedicalRecord> getAllMedicalRecords(){
		return medicalRecordRepository.findAll();
	}
	
	public Optional<MedicalRecord> getMedicalRecordById(Integer id){
		return medicalRecordRepository.findById(id);
	}
	
	public List<MedicalRecord> getMedicalRecordByPatient(Integer  patientId){
		return medicalRecordRepository.findByPatientPatientId(patientId);
	}
	
	public List<MedicalRecord> getMedicalRecordByDoctor(Integer doctorId){
		return medicalRecordRepository.findMedicalRecordByDoctorId(doctorId);
	}
	
	public List<MedicalRecord> getMedicalRecordByAppointment(Integer appointmentId){
		return medicalRecordRepository.findMedicalRecordsByAppointmentId(appointmentId);
	}
	
}
