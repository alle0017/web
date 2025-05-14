package com.webapp.Controller.Auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import com.webapp.Beans.User;
import com.webapp.Exceptions.AutenticationFailedException;
import com.webapp.Exceptions.DataBaseProcessingException;

@WebServlet("/auth/login")
public class Login extends AuthBaseServlet {
	private static final long serialVersionUID = 1L;
       
    public Login() {
        super();
    }

    public void init() throws ServletException{
    	super.init();
    }
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		if(username == null || username.isEmpty() || password == null || password.isEmpty()) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST,"Incorrect arguments: passing null or empty arguments");
		}
		else {
		
			try {
				//tries to autenticate and gets informations about the user
				User u = authService.autenticate(username, password);
				
				//if successful uses tokenService to create a new token
				tokenService.createToken(response, u.getId());
			}
			
			catch (DataBaseProcessingException e){
				
				//Error in userDao.login()
				response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,"Internal database processing error");
			}
			catch (AutenticationFailedException e) {
				
				//Wrong credentials, forwarding to Login to do another autentication
				request.getRequestDispatcher("Login.jsp").forward(request,response);
			}
			
		}
	}

}
