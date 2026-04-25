package com.webapp.Exceptions;

public class ShutdownException extends Exception {
      private static final long serialVersionUID = 1L;

      public ShutdownException() {
            super("error recorded on system shutdown");
      }
}
