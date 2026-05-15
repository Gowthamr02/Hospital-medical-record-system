package com.HospitalRecordSystem.service;

import java.util.List;
import java.util.Optional;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.HospitalRecordSystem.dao.MedicalRecordDao;
import com.HospitalRecordSystem.dto.ResponseStructure;
import com.HospitalRecordSystem.entity.MedicalRecord;
import com.HospitalRecordSystem.exception.IdNotFoundException;

@Service
public class MedicalRecordService {
	
	@Autowired
	private MedicalRecordDao medicalRecordDao;
	
	public ResponseEntity<ResponseStructure<MedicalRecord>> saveMedicaRecord(MedicalRecord medicalRecord){
		ResponseStructure<MedicalRecord> response = new ResponseStructure<MedicalRecord>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("MedicaRecord Saved Successfully");
		response.setData(medicalRecordDao.saveMedicalRecord(medicalRecord));
		return new ResponseEntity<ResponseStructure<MedicalRecord>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getAllMedicalRecords(){
		ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<List<MedicalRecord>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("MedicalRecords");
		response.setData(medicalRecordDao.getAllMedicalRecords());
		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response,HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<MedicalRecord>> getMedicalRecordById(Integer id){
		Optional<MedicalRecord> opt = medicalRecordDao.getMedicalRecordById(id);
		if(opt.isPresent()) {
			ResponseStructure<MedicalRecord> response = new ResponseStructure<MedicalRecord>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("This Is The MedicalRecord");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<MedicalRecord>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Record Not Found Since Id Is Invalid");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMedicalRecordByPatient(Integer patientId){
		List<MedicalRecord> records = medicalRecordDao.getMedicalRecordByPatient(patientId);
		if(records.isEmpty()) {
			throw new IdNotFoundException("No Medicalrecords Found");
		}
		ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<List<MedicalRecord>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("MedicalRecords Found");
		response.setData(records);
		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> getMediicalByDoctor(Integer doctorId){
		List<MedicalRecord> records = medicalRecordDao.getMedicalRecordByDoctor(doctorId);
		if(records.isEmpty()) {
			throw new IdNotFoundException("No MedicalRecords Found");
		}
		ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<List<MedicalRecord>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("MedicalRecords Found Successfully");
		response.setData(records);
		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>>  getMedicalRecordsByAppointment(Integer appointmentId){
		List<MedicalRecord> records = medicalRecordDao.getMedicalRecordByAppointment(appointmentId);
		if(records.isEmpty()) {
			throw new IdNotFoundException("No MedicalRecords Found  ");
		}
		ResponseStructure<List<MedicalRecord>> response = new ResponseStructure<List<MedicalRecord>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("MedicalRecords Found Successfully");
		response.setData(records);
		
		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(response,HttpStatus.OK);
	}
}
