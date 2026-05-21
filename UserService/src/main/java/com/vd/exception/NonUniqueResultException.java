package com.vd.exception;
@SuppressWarnings("serial")
public class NonUniqueResultException extends RuntimeException {

	public NonUniqueResultException() {
		super();
	}

	public NonUniqueResultException(String message, Throwable cause) {
		super(message, cause);
	}
	
}
