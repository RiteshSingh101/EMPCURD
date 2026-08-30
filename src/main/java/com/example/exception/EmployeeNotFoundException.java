package com.example.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class EmployeeNotFoundException {
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<String> handleEmployeeNotFound(RuntimeException e){
		return new ResponseEntity<>
		(e.getMessage(),HttpStatus.NOT_FOUND
		);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<String> handleValidationException(MethodArgumentNotValidException ex){
		
		String message = ex.getBindingResult()
				.getFieldErrors()
				.get(0)
				.getDefaultMessage();
		
		return ResponseEntity
				.status(HttpStatus.BAD_REQUEST)
				.body(message);
		
	}
}
