package com.webapp.Controller.Auth;

import java.io.IOException;
import java.sql.SQLException;
import com.webapp.Beans.RequestContext;
import com.webapp.Dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/app/logout")
public class Logout extends AuthBaseServlet {
	private static final long serialVersionUID = 1L;

	public Logout() {
		super();
	}

	@Override
	public void init() throws ServletException {
		super.init();
	}

	@Override
    protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		RequestContext ctx = new RequestContext(request);
		UserDao userDao = new UserDao(getConnection());
		int id;
		boolean loggedOut = false;

		// check if user has context
		if (!request.getSession().isNew()) {

			// check if context has userId
			if (ctx.hasUserId()) {

				id = ctx.getUserId();
				try {
					loggedOut = userDao.logout(id);
				} catch (SQLException e) {
					response.sendError(
							HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
							"Internal database processing error");
				} finally {
					if (loggedOut) {
						// check if user has token
						if (tokenService.validateRequest(request)) {

							// delete associated token
							tokenService.deleteToken(request, response);
						}
						// redirect to login

						//response.sendRedirect(request.getContextPath() + "/auth/login");
						request.getRequestDispatcher("/login").forward(request, response);
					} else {
						response.sendError(
								HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
								"Database could not remove user data from table");
					}
				}
			}
		}
	}
}
