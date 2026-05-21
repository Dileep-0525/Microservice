package com.vd.exception;

@SuppressWarnings("serial")
public class DataIntegrityViolationException extends RuntimeException {

	public DataIntegrityViolationException() {
		super();
	}

	public DataIntegrityViolationException(String message, Throwable cause) {
		super(message, cause);
	}
	
}
