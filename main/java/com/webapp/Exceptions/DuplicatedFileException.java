package com.webapp.Exceptions;

public class DuplicatedFileException extends Exception {
      private static final long serialVersionUID = 1L;

	public DuplicatedFileException( String filename ){
            super( "file with name " + filename + "already exists" );
      }
}
