package com.HospitalRecordSystem.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.HospitalRecordSystem.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
	
	List<Doctor> findBySpecification(String specification);
	
	List<Doctor> findByDepartment_DepartmentName(String departmentName);
	
	List<Doctor> findByAvailableDays(String availableDays);
	
	@Query("""
		       SELECT DISTINCT d 
		       FROM Doctor d JOIN d.appointments a  WHERE a.patient.patientId = :patientId""")
		List<Doctor> findDoctorsByPatientId( Integer patientId);
	
	@Query("""
		       SELECT d
		       FROM Doctor d
		       JOIN d.appointments a
		       WHERE a.appointmentId = ?1
		       """)
		Doctor findDoctorByAppointmentId(Integer appointmentId);


	

}
