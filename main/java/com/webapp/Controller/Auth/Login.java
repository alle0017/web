package com.webapp.Controller.Auth;

import java.io.IOException;
import com.webapp.Beans.User;
import com.webapp.Exceptions.AutenticationFailedException;
import com.webapp.Exceptions.DataBaseProcessingException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/auth/login")
public class Login extends AuthBaseServlet {
	private static final long serialVersionUID = 1L;

	public Login() {
		super();
	}

	@Override
	public void init() throws ServletException {
		super.init();
	}

	@Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		if (username == null
				|| username.isEmpty()
				|| password == null
				|| password.isEmpty()
				|| password.length() >= 250
				|| username.length() >= 250) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST,
					"Incorrect arguments: passing null or empty arguments");
		} else {

			try {
				// tries to autenticate and gets informations about the user
				User u = authService.autenticate(username, password);

				// if successful uses tokenService to create a new token
				tokenService.createToken(request, response, u.getId());

				// forward to playlist page
				response.sendRedirect(request.getContextPath() + "/app/home");
				// request.getRequestDispatcher("/app/home").forward(request, response);
			}

			catch (DataBaseProcessingException e) {

				// Error in userDao.login()
				response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
						"Internal database processing error");
			} catch (AutenticationFailedException e) {

				// Wrong credentials, forwarding to Login to do another autentication
				// request.getRequestDispatcher("/login").forward(request, response);
				response.sendRedirect(request.getContextPath() + "/login");
			} catch (Exception e) {
				e.printStackTrace();
				response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
						e.getMessage());
			}
		}
	}

}
