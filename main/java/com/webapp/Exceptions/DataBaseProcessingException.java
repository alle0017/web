package com.webapp.Exceptions;

public class DataBaseProcessingException extends Exception{
	private static final long serialVersionUID = 1L;

	public DataBaseProcessingException() {
		super("Database internal processing error");
	}
}
