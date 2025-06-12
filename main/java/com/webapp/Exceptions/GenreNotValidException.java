package com.webapp.Exceptions;

public class GenreNotValidException extends Exception{
    private static final long serialVersionUID = 1L;

    public GenreNotValidException() {
        super("Inserted genre is not recognized by the application");
    }

}
