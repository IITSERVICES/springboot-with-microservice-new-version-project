package com.iits.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandling {

	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleEmployeeNotFoundException(EmployeeNotFoundException e) {
		ErrorResponse er = new ErrorResponse(HttpStatus.NOT_FOUND + "", e.getMessage(), LocalDateTime.now());
		return ResponseEntity.ok(er);

	}

	// define the method to handle this : HttpRequestMethodNotSupportedException

	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<ErrorResponse> httpRequestMethodNotSupportedException(
			HttpRequestMethodNotSupportedException e) {

		ErrorResponse er = new ErrorResponse(HttpStatus.NOT_FOUND + "", e.getMessage(), LocalDateTime.now());
		return ResponseEntity.ok(er);
	}

}
