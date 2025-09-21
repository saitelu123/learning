package com.learn.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NotFoundException extends RuntimeException {

	private static final Logger logger = LoggerFactory.getLogger(NotFoundException.class);

	public NotFoundException(String msg) {
		super(msg);
		logger.error("NotFoundException occurred: {}", msg);
	}
}
