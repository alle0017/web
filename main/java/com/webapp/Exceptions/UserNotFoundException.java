package com.webapp.Exceptions;

public class UserNotFoundException extends Exception{
    private static final long serialVersionUID = 1L;

    public UserNotFoundException() {
        super("Given id doesn't match any existing user");
    }

}
