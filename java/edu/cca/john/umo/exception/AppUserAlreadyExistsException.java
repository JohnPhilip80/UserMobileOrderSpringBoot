package edu.cca.john.umo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class AppUserAlreadyExistsException extends RuntimeException {
	public AppUserAlreadyExistsException(String message) {
		super(message);
	}
}
