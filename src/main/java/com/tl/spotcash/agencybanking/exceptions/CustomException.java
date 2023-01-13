package com.tl.spotcash.agencybanking.exceptions;

/**
 *
 * @author clifford.owino
 */
public class CustomException extends Exception {
	private static final long serialVersionUID = 234532415451244125L;

	public CustomException() {
	}

	public CustomException(String message) {
		super(message);
	}

	public CustomException(Throwable cause) {
		super(cause);
	}

	public CustomException(String message, Throwable cause) {
		super(message, cause);
	}

	public CustomException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}
    
}
