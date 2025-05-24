package com.webapp.Exceptions;

public class DataBaseProcessingException extends Exception {
	private static final long serialVersionUID = 1L;

	private static String getStack(Exception e) {
		String stack = "";
		StackTraceElement[] trace = e.getStackTrace();

		for (int i = 0; i < trace.length; i++) {
			stack += trace[i].toString() + "\n";
		}

		return stack;
	}

	public DataBaseProcessingException() {
		super("Database internal processing error");
	}

	public DataBaseProcessingException(Exception e) {
		super("Database internal processing error: " + e.getMessage() + "\n" + getStack(e));
	}
}
