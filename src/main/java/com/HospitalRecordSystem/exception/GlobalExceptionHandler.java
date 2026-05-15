package com.HospitalRecordSystem.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.HospitalRecordSystem.dto.ResponseStructure;


@ControllerAdvice
public class GlobalExceptionHandler  extends ResponseEntityExceptionHandler{

	@ExceptionHandler(IdNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleINF(IdNotFoundException exception){
		ResponseStructure<String> response = new ResponseStructure<String>();
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage(exception.getMessage());
		response.setData("Failure");
		return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ResponseStructure<String>> handleDuplicateEntry(
	        DataIntegrityViolationException ex) {

	    ResponseStructure<String> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.CONFLICT.value());
	    response.setMessage("Email or Phone Number already exists");
	    response.setData("Duplicate Entry");

	    return new ResponseEntity<>(response, HttpStatus.CONFLICT);
	}

	
}
