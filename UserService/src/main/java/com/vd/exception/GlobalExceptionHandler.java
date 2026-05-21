package com.vd.exception;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.vd.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {


	    @ExceptionHandler(NoDataFoundException.class)
	    public ResponseEntity<ErrorResponse> handleNoDataFoundException(
	            NoDataFoundException ex) {

	        return buildResponse(
	        		"Requested data not found",
	                ex.getMessage(),
	                HttpStatus.BAD_REQUEST);
	    }

	    @ExceptionHandler(GlobalException.class)
	    public ResponseEntity<ErrorResponse> handleGlobalException(
	            GlobalException ex) {

	        return buildResponse(
	        		 "Bad Request Error",
	                ex.getMessage(),
	                HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(DataAccessException.class)
	    public ResponseEntity<ErrorResponse> handleDataAccessException(
	            DataAccessException ex) {

	        return buildResponse(
	        		"An error occurred while accessing data",
	                ex.getMessage(),
	                HttpStatus.INTERNAL_SERVER_ERROR);
	    }

	    @ExceptionHandler(DataIntegrityViolationException.class)
	    public ResponseEntity<ErrorResponse> handleDataIntegrityViolationException(
	            DataIntegrityViolationException ex) {

	        return buildResponse(
	        		"Unable to process request due to data integrity issue",
	                ex.getMessage(),
	                HttpStatus.UNPROCESSABLE_ENTITY);
	    }

	    @ExceptionHandler(NonUniqueResultException.class)
	    public ResponseEntity<ErrorResponse> handleNonUniqueResultException(
	            NonUniqueResultException ex) {

	        return buildResponse(
	                "Duplicate records exist in database",
	                ex.getMessage(),
	                HttpStatus.CONFLICT);
	    }

	    private ResponseEntity<ErrorResponse> buildResponse(String error,String message,
	            HttpStatus status) {

	        ErrorResponse response = new ErrorResponse();
	        response.setErrors(List.of(error));
	        response.setMessage(message);
	        response.setStatusCode(status.value());
	        response.setTimestamp(LocalDateTime.now());

	        return new ResponseEntity<>(response, status);
	    }
	
}
