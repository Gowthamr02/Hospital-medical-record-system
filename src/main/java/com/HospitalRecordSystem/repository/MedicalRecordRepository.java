package com.HospitalRecordSystem.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HospitalRecordSystem.entity.MedicalRecord;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Integer> {

	List<MedicalRecord> findByPatient(Integer patientId);
	
	List<MedicalRecord> findByPatientPatientId(Integer patientId);
	
	@Query("SELECT DISTINCT m FROM MedicalRecord m JOIN m.patient p JOIN Appointment a ON a.patient.patientId = p.patientId WHERE a.doctor.doctorId = :doctorId")
	List<MedicalRecord> findMedicalRecordByDoctorId(@Param("doctorId")  Integer doctorId);
	
	@Query("select m from MedicalRecord m join Appointment a on m.patient = a.patient where a.appointmentId = :appointmentId")	
	List<MedicalRecord> findMedicalRecordsByAppointmentId(@Param("appointmentId") Integer appointmentId);
	
	
}
