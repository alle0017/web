package com.webapp.Controller.Auth;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Logout extends AuthBaseServlet{
	private static final long serialVersionUID = 1L;
	
	public Logout() {
		super();
	}
	
	@Override
	public void init() throws ServletException{
    	super.init();
    }
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		
		//
	}
}
