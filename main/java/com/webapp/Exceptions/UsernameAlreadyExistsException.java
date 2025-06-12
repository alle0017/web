package com.webapp.Exceptions;

public class UsernameAlreadyExistsException extends Exception{
    private static final long serialVersionUID = 1L;
    public UsernameAlreadyExistsException() {
        super("Username is already taken!");
    }

}
