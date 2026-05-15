package com.HospitalRecordSystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HospitalRecordSystem.entity.Prescription;

public interface PrescriptionRepository  extends JpaRepository<Prescription, Integer>{

	
	Optional<Prescription> findByMedicalRecordRecordId(Integer id);
	
	List<Prescription> findByMedicalRecordPatientPatientId(Integer id);
}
