package com.bank.exception;

import org.springframework.http.HttpStatus;

/**
 * Checked exception thrown when a resource violates uniqueness constraints
 * (HTTP 409 Conflict).
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
public class ConflictException extends BaseException {

	private static final long serialVersionUID = 436306925298289610L;
	private static final HttpStatus status = HttpStatus.CONFLICT;

	/**
	 * Constructs a ConflictException with a custom error message.
	 *
	 * @param message detail message
	 */
	public ConflictException(String message) {
		super(status, message);
	}

	/**
	 * Constructs a ConflictException with a default message.
	 */
	public ConflictException() {
		super(status, "Conflict Occured");
	}
}