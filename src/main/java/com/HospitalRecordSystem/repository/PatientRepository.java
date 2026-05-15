package com.HospitalRecordSystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HospitalRecordSystem.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
	
	Optional<Patient> findByPhoneNumber(Long phoneNumber);
	
	List<Patient> findByAgeGreaterThan(Integer age);
	
	@Query("SELECT a.patient FROM Appointment a WHERE a.appointmentId = :appointmentId")
	Patient findPatientByAppointmentId(@Param ("appointmentId") Integer appointmentId );
	
	@Query("select m.patient from MedicalRecord m where m.recordId = :recordId")
	Patient findPatientByMedicalRecordId(@Param("recordId") Integer recordId);

}
