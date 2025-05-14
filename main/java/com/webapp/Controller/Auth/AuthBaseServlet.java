package com.webapp.Controller.Auth;

import jakarta.servlet.ServletException;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.AuthService;
import com.webapp.Services.TokenService;

public class AuthBaseServlet extends DataBaseServlet {
	private static final long serialVersionUID = 1L;
	protected AuthService authService;
	protected TokenService tokenService;
       
    @Override
    public void init() throws ServletException{
    	super.init();
    	authService = new AuthService(this.getConnection());
    	tokenService = new TokenService();
    }
}
