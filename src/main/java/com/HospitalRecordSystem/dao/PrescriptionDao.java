package com.HospitalRecordSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.HospitalRecordSystem.dto.ResponseStructure;
import com.HospitalRecordSystem.entity.MedicalRecord;
import com.HospitalRecordSystem.entity.Prescription;
import com.HospitalRecordSystem.exception.IdNotFoundException;
import com.HospitalRecordSystem.repository.MedicalRecordRepository;
import com.HospitalRecordSystem.repository.PrescriptionRepository;

@Repository
public class PrescriptionDao {

	@Autowired
	private PrescriptionRepository prescriptionRepository;
	
	@Autowired
	private MedicalRecordRepository medicalRecordRepository;
	
	public Prescription savePrescription(Prescription prescription) {
		if(prescription.getMedicalRecord() == null) {
			throw new IdNotFoundException("MedicalRecord Id Must Be Provided");
		}
		Integer mId = prescription.getMedicalRecord().getRecordId();
		Optional<MedicalRecord> opt = medicalRecordRepository.findById(mId);
		if(opt.isPresent()) {
			prescription.setMedicalRecord(opt.get());
			return prescriptionRepository.save(prescription);
		}
		else {
			throw new IdNotFoundException("Medical Record Not Found");
		}
	}
	
	public List<Prescription> getAllPrescriptions(){
		return prescriptionRepository.findAll();
	}
	public Optional<Prescription> getPrescriptionById(Integer id){
		return prescriptionRepository.findById(id);
	}
	
	public Prescription getPrescriptionByMedicalRecord(Integer recordId) {
		return prescriptionRepository.findByMedicalRecordRecordId(recordId).orElse(null);
	}
	
	public List<Prescription> getPrescriptionByPatient(Integer patientId){
		return prescriptionRepository.findByMedicalRecordPatientPatientId(patientId);
	}
	
	
  }
