package com.product.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.product.dto.ExceptionDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(CategoryAlreadyExistException.class)
	public ResponseEntity<ExceptionDTO> handleCategoryAlredyExistException(CategoryAlreadyExistException ex,
			WebRequest webRequest) {
		ExceptionDTO exceptionDTO = new ExceptionDTO(webRequest.getDescription(false), HttpStatus.CONFLICT,
				ex.getMessage(), LocalDateTime.now());
		return new ResponseEntity<>(exceptionDTO, HttpStatus.CONFLICT);
	}

	@ExceptionHandler(CategoryNotFoundException.class)
	public ResponseEntity<ExceptionDTO> handleCategoryNotFoundException(CategoryNotFoundException ex,
			WebRequest webRequest) {
		ExceptionDTO exceptionDTO = new ExceptionDTO(webRequest.getDescription(false), HttpStatus.NOT_FOUND,
				ex.getMessage(), LocalDateTime.now());
		return new ResponseEntity<>(exceptionDTO, HttpStatus.NOT_FOUND);
	}

//	@ExceptionHandler(Exception.class)
//	public ResponseEntity<ExceptionDTO> handleGlobalException(Exception ex, WebRequest webRequest) {
//		ExceptionDTO exceptionDTO = new ExceptionDTO(webRequest.getDescription(false), HttpStatus.INTERNAL_SERVER_ERROR,
//				ex.getMessage(), LocalDateTime.now());
//		return new ResponseEntity<>(exceptionDTO, HttpStatus.INTERNAL_SERVER_ERROR);
//	}
}
