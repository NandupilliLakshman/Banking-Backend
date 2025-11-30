package com.lakshman.banking_application.exception;

public class ResourceNotFoundException extends  RuntimeException{
	public ResourceNotFoundException(String message) {
		super(message);
	}

}
