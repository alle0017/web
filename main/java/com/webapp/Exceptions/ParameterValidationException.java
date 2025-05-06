package com.webapp.Exceptions;

public class ParameterValidationException extends Exception {
      public ParameterValidationException() {
            super("invalid parameter was passed as part of the request");
      }

      public ParameterValidationException(String param) {
            super("invalid parameter was passed as part of the request: " + param);
      }
}
