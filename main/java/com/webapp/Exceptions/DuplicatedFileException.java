package com.webapp.Exceptions;

public class DuplicatedFileException extends Exception {
      public DuplicatedFileException( String filename ){
            super( "file with name " + filename + "already exists" );
      }
}
