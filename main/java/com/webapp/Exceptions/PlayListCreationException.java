package com.webapp.Exceptions;

public class PlayListCreationException extends Exception {
      private static final long serialVersionUID = 1L;
	public PlayListCreationException() {
            super("error while creating a playlist");
      }
      public PlayListCreationException( String arg ) {
            super("error while creating a playlist " + arg);
      }
}
