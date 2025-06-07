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

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		if (username == null
				|| username.isEmpty()
				|| password == null
				|| password.isEmpty()
				|| username.length() >= 250
				|| password.length() >= 250) {
			/*
			 * response.sendError(HttpServletResponse.SC_BAD_REQUEST,
			 * "Incorrect arguments: passing null or empty arguments");
			 */
			response.sendRedirect(request.getContextPath() + "/login?error="
					+ "Incorrect arguments: passing null or empty arguments");
		} else {

			try {
				// tries to autenticate and gets informations about the user
				User u = authService.autenticate(username, password);

				// if successful uses tokenService to create a new token
				tokenService.createToken(request, response, u.getId());
				response.sendRedirect(request.getContextPath() + "/app/home");
			} catch (DataBaseProcessingException e) {
				response.sendRedirect(request.getContextPath() + "/login?error=internal error");
			} catch (AutenticationFailedException e) {
				response.sendRedirect(request.getContextPath() + "/login?error=authentication failed");
			} catch (Exception e) {
				e.printStackTrace();
				response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
						e.getMessage());
			}
		}
	}

}
