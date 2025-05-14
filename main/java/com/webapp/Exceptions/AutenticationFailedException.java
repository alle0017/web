package com.webapp.Exceptions;

public class AutenticationFailedException extends Exception{
	private static final long serialVersionUID = 1L;
	public AutenticationFailedException () {
		super("Autentication failed: wrong user or password");
	}

}
