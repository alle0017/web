package com.webapp.Exceptions;

public class PlayListCreationException extends Exception {
      public PlayListCreationException() {
            super("error while creating a playlist");
      }
      public PlayListCreationException( String arg ) {
            super("error while creating a playlist " + arg);
      }
}
