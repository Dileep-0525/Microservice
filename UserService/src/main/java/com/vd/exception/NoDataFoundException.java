package com.vd.exception;
@SuppressWarnings("serial")
public class NoDataFoundException extends RuntimeException {

	public NoDataFoundException() {
		super();
	}

	public NoDataFoundException(String message, Throwable cause) {
		super(message, cause);
	}
	
}
