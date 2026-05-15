package com.HospitalRecordSystem.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.HospitalRecordSystem.dao.AppointmentDao;
import com.HospitalRecordSystem.dto.ResponseStructure;
import com.HospitalRecordSystem.entity.Appointment;
import com.HospitalRecordSystem.entity.AppointmentStatus;
import com.HospitalRecordSystem.entity.Patient;
import com.HospitalRecordSystem.exception.IdNotFoundException;

@Service
public class AppointmentService {

	@Autowired
	private AppointmentDao appointmentDao;
	
	
	public ResponseEntity<ResponseStructure<Appointment>> saveAppointment(Appointment appointment){
		ResponseStructure<Appointment> response = new ResponseStructure<Appointment>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Appointment Record Saved");
		response.setData(appointmentDao.saveAppointment(appointment));
		return new ResponseEntity<ResponseStructure<Appointment>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAllAppointment(){
		ResponseStructure<List<Appointment>> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Appoimet Records");
		response.setData(appointmentDao.getAllappointment());
		return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<Appointment>> getAppointmentById(Integer id){
		Optional<Appointment> opt = appointmentDao.getAppointmentById(id);
		if(opt.isPresent()) {
			ResponseStructure<Appointment> response = new ResponseStructure<Appointment>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("This Is The Appointment Record");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Appointment>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Appointment Not Found ");
		}
	}
	
	public ResponseEntity<ResponseStructure<Appointment>> deleteAppointment(Integer id){
		Optional<Appointment> opt = appointmentDao.getAppointmentById(id);
		if(opt.isPresent()) {
			ResponseStructure<Appointment> response = new ResponseStructure<Appointment>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointment Record Deleted Successfully");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Appointment>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Appointment Record Not Found Since Id Is Invalid");
		}
	}
	
	public ResponseEntity<ResponseStructure<Appointment>> updateAppointment(Appointment appointment){
		if(appointment.getAppointmentId() == null) {
			throw new IdNotFoundException("Appoinment Id Must be Provided To Update The Record");
		}
		Optional<Appointment> opt = appointmentDao.getAppointmentById(appointment.getAppointmentId());
		if(opt.isPresent()) {
			ResponseStructure<Appointment> response = new ResponseStructure<Appointment>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Appointment Record Updated successfully");
			response.setData(appointmentDao.saveAppointment(appointment));
			return new ResponseEntity<ResponseStructure<Appointment>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Appointment Record Not Found Since Id Is Invalid");
		}
	}
	
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> getByStatus(AppointmentStatus status){
		List<Appointment> appointment = appointmentDao.getByStatus(status);
		if(appointment.isEmpty()) {
			throw new IdNotFoundException("No Appointment Found with Status" +status);
		}
		ResponseStructure<List<Appointment>> response = new ResponseStructure<List<Appointment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Appointment Record");
		response.setData(appointment);
		return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentByDate(LocalDate date){
		List<Appointment> appointments = appointmentDao.getAppointmentByDate(date);
		if(appointments.isEmpty()) {
			throw new IdNotFoundException("No Appointment Records Available on this Date");
		}
		ResponseStructure<List<Appointment>> response = new ResponseStructure<List<Appointment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Appointments Founded Successfully");
		response.setData(appointments);
		return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentByDoctor(Integer doctorId){
		List<Appointment> appointmnetns = appointmentDao.getAppointmentsByDcoctor(doctorId);
		
		if(appointmnetns.isEmpty()) {
			throw new IdNotFoundException("No Appointment Found For This Doctor");
		}
		ResponseStructure<List<Appointment>> response = new ResponseStructure<List<Appointment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Appointments Found Successfully");
		response.setData(appointmnetns);
		return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Appointment>>> getAppointmentBYPatient(Integer patientId){
		List<Appointment> appointments = appointmentDao.getAppointmentByPatient(patientId);
		if(appointments.isEmpty()) {
			throw new IdNotFoundException("No Appointment For This Patient");
		}
		ResponseStructure<List<Appointment>> response = new ResponseStructure<List<Appointment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Appointment Found Successfully");
		response.setData(appointments);
		return new ResponseEntity<ResponseStructure<List<Appointment>>>(response,HttpStatus.OK);
	}
}
