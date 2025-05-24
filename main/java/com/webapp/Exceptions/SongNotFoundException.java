package com.webapp.Exceptions;

public class SongNotFoundException extends Exception{
	private static final long serialVersionUID = 1L;
	public SongNotFoundException() {
		super("Requested song doesn't exist for user");
	}

}
