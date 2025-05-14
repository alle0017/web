package com.webapp.Exceptions;

public class ParameterValidationException extends Exception {
      private static final long serialVersionUID = 1L;

	public ParameterValidationException() {
            super("invalid parameter was passed as part of the request");
      }

      public ParameterValidationException(String param) {
            super("invalid parameter was passed as part of the request: " + param);
      }
}
