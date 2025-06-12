package com.webapp.Controller.Auth;

import java.io.IOException;
import com.webapp.Beans.User;
import com.webapp.Exceptions.DataBaseProcessingException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/*
 * TODO:
 * - add existing page to successful forward
 */
@WebServlet("/auth/Register")
public class Register extends AuthBaseServlet {
	private static final long serialVersionUID = 1L;

	public Register() {
		super();
	}

	@Override
	public void init() throws ServletException {
		super.init();
	}

	@Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String name = request.getParameter("name");
		String surname = request.getParameter("surname");
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		if (username == null
				|| username.isEmpty()
				|| password == null
				|| password.isEmpty()
				|| name == null
				|| name.isEmpty()
				|| surname == null
				|| surname.isEmpty()
				|| password.length() >= 250
				|| username.length() >= 250
				|| name.length() >= 250
				|| surname.length() >= 250) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST,
					"Incorrect arguments: passing null or empty arguments");
		} else {
			try {
				User u = authService.register(name, surname, username, password);

				tokenService.createToken(request, response, u.getId());

				request.getRequestDispatcher("/app/home").forward(request, response);

			} catch (DataBaseProcessingException e) {
				response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
						"Internal database processing error" + e.getMessage());
			}
		}

	}

}
