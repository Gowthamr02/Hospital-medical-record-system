package com.HospitalRecordSystem.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;

import com.HospitalRecordSystem.dto.ResponseStructure;
import com.HospitalRecordSystem.entity.Appointment;
import com.HospitalRecordSystem.entity.AppointmentStatus;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

	List<Appointment> findByStatus(AppointmentStatus status);
	
	@Query("select a from Appointment a where DATE(a.appointmentDateTime)= :date")
	List<Appointment> findByAppointmentDate(@Param("date") LocalDate date);
	
	
	List<Appointment> findByDoctorDoctorId(Integer doctorid);
	
	List<Appointment> findByPatientPatientId(Integer patientId);
	
}
