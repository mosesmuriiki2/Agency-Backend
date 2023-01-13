package com.tl.spotcash.agencybanking.exceptions;


/**
 * Authentication exception when integrating with Ozone end points.
 */
public class OzoneAuthenticationException extends Exception {
	private static final long serialVersionUID = 234532415451244125L;

	public OzoneAuthenticationException() {
	}

	public OzoneAuthenticationException(String message) {
		super(message);
	}

	public OzoneAuthenticationException(Throwable cause) {
		super(cause);
	}

	public OzoneAuthenticationException(String message, Throwable cause) {
		super(message, cause);
	}

	public OzoneAuthenticationException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

}
