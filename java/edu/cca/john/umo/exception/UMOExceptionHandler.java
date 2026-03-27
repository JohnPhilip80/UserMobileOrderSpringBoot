package edu.cca.john.umo.exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class UMOExceptionHandler {
	@ExceptionHandler(AppUserNotFoundException.class)
	public ResponseEntity<UMOErrorMessage> handleAppUserNotFoundException(
			AppUserNotFoundException ex,WebRequest req){
		return new ResponseEntity<UMOErrorMessage>(
				new UMOErrorMessage(
						HttpStatus.NOT_FOUND.value(),
						new Date(),
						ex.getMessage(),
						req.getDescription(false)),
				HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(MobileNotFoundException.class)
	public ResponseEntity<UMOErrorMessage> handleMobileNotFoundException(
			MobileNotFoundException ex,WebRequest req){
		return new ResponseEntity<UMOErrorMessage>(
				new UMOErrorMessage(
						HttpStatus.NOT_FOUND.value(),
						new Date(),
						ex.getMessage(),
						req.getDescription(false)),
				HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(OrderNotFoundException.class)
	public ResponseEntity<UMOErrorMessage> handleOrderNotFoundException(
			OrderNotFoundException ex,WebRequest req){
		return new ResponseEntity<UMOErrorMessage>(
				new UMOErrorMessage(
						HttpStatus.NOT_FOUND.value(),
						new Date(),
						ex.getMessage(),
						req.getDescription(false)),
				HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(AppUserAlreadyExistsException.class)
	public ResponseEntity<UMOErrorMessage> handleAppUserAlreadyExistsException(
			AppUserAlreadyExistsException ex,WebRequest req){
		return new ResponseEntity<UMOErrorMessage>(
				new UMOErrorMessage(
						HttpStatus.CONFLICT.value(),
						new Date(),
						ex.getMessage(),
						req.getDescription(false)),
				HttpStatus.CONFLICT);
	}
}
