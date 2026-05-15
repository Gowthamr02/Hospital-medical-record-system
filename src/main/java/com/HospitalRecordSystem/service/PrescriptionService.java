 package com.HospitalRecordSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.HospitalRecordSystem.dao.PrescriptionDao;
import com.HospitalRecordSystem.dto.ResponseStructure;
import com.HospitalRecordSystem.entity.Prescription;
import com.HospitalRecordSystem.exception.IdNotFoundException;

@Service
public class PrescriptionService {

	
	@Autowired
	private PrescriptionDao  prescriptionDao;
	
	public ResponseEntity<ResponseStructure<Prescription>> savePrescription(Prescription prescription){
		ResponseStructure<Prescription> response = new ResponseStructure<Prescription>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Prescription Record Saved Successfully");
		response.setData(prescriptionDao.savePrescription(prescription));
		return new ResponseEntity<ResponseStructure<Prescription>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Prescription>>> getAllPrescriptions(){
		ResponseStructure<List<Prescription>> response = new ResponseStructure<List<Prescription>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All Prescription Records");
		response.setData(prescriptionDao.getAllPrescriptions());
		return new ResponseEntity<ResponseStructure<List<Prescription>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Prescription>> getPrescrciptionById(Integer id){
		Optional<Prescription> opt = prescriptionDao.getPrescriptionById(id);
		if(opt.isPresent()) {
			ResponseStructure<Prescription> response = new ResponseStructure<Prescription>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("This Is The Prescription Id");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Prescription>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Prescription Record Not Found Since Id Is Invalid");
		}
	}
	
	public ResponseEntity<ResponseStructure<Prescription>> getPrescriptionByMedicalRecord(Integer recordId){
		Prescription prescription = prescriptionDao.getPrescriptionByMedicalRecord(recordId);
		if(prescription == null) {
			throw new IdNotFoundException("Prescription Not Found For This MedicaRecord");
		}
		ResponseStructure<Prescription> response = new ResponseStructure<Prescription>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Prescription Found  Successfully");
		response.setData(prescription);
		return new ResponseEntity<ResponseStructure<Prescription>>(response,HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<List<Prescription>>> getPrescriptionByPatient(Integer patientId){
		List<Prescription> prescriptions = prescriptionDao.getPrescriptionByPatient(patientId);
		if(prescriptions.isEmpty()) {
			throw new IdNotFoundException("No Prescriptions Found");
		}
		ResponseStructure<List<Prescription>> response = new ResponseStructure<List<Prescription>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Prescription Found Successfully");
		response.setData(prescriptions);
		
		return new  ResponseEntity<ResponseStructure<List<Prescription>>>(response,HttpStatus.OK);
	}
}
