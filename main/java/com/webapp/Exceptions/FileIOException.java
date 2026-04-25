package com.webapp.Exceptions;

public class FileIOException extends Exception {
      private static final long serialVersionUID = 1L;

	public FileIOException( String filename, String message ){
            super( "file with name " + filename + " read or write operation failed with message " + message );
      }
}