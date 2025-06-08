package com.webapp.Exceptions;

public class ShutdownException extends Exception {
      public ShutdownException() {
            super("error recorded on system shutdown");
      }
}
