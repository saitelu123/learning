package com.learn.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InvalidDataException extends RuntimeException{
	 private static final Logger logger = LoggerFactory.getLogger(InvalidDataException.class);

	public InvalidDataException(String message) {
		super(message);
		logger.error("InvalidDataException occured ::: {} ", message);
	}
	 
	   public InvalidDataException(String message, Throwable cause) {
	        super(message, cause);
	        logger.error("InvalidDataException occurred ::: {}   -> cause ::: {} ", message, cause);
	    }

}
