package com.learn.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.learn.utils.InvalidDataException;
import com.learn.utils.NotFoundException;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

	@Getter
	static class Error {
		private final String reason;
		private final String message;
		Map<String, String> errors = new HashMap<>();

		public Error(String reason, String message) {
			super();
			this.reason = reason;
			this.message = message;
		}

		public Error(String reason, String message, Map<String, String> errors) {
			super();
			this.reason = reason;
			this.message = message;
			this.errors = errors;
		}

	}

	// 400 error bad request
	@ExceptionHandler(InvalidDataException.class)
	@ResponseBody
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Error handleInvalidDataException(InvalidDataException ex) {
		log.warn(ex.getMessage());
		return new Error(HttpStatus.BAD_REQUEST.getReasonPhrase(), ex.getMessage());
	}

	// 404 error not found
	@ExceptionHandler(NotFoundException.class)
	@ResponseBody
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Error handleNotFoundException(NotFoundException ex) {
		log.warn(ex.getMessage());
		return new Error(HttpStatus.NOT_FOUND.getReasonPhrase(), ex.getMessage());
	}

	// 500 internal server error
	@ExceptionHandler(Exception.class)
	@ResponseBody
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public Error handleUnknownException(Exception ex) {
		log.error(ex.getMessage());
		return new Error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(), ex.getMessage());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseBody
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Error handleValidationExceptions(MethodArgumentNotValidException ex) {
		Map<String, String> errors = new HashMap<>();
		ex.getBindingResult().getFieldErrors()
				.forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
		return new Error(HttpStatus.BAD_REQUEST.getReasonPhrase(), ex.getMessage(), errors);
	}

}
