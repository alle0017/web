package com.webapp;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import com.webapp.Beans.User;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Dao.UserDao;

/**
 * Servlet implementation class Login

 */

/*TODO:
 * 	- gestione dell'errore di autenticazione
 *  - generazione del token
 *  - come capisco se un token è già stato generato (controllo fatto da altra servlet?)	
 */

@WebServlet("/Login")
public class Login extends DataBaseServlet {
	private static final long serialVersionUID = 1L;
	private Connection connection = null;
       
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
		if(username == null || password == null) {
			response.sendError(505,"Incorrect arguments: passing null arguments");
		}
		else {
			UserDao userDao = new UserDao(connection);
			User u = null;
			try {
				u = userDao.login(username, password);
			}
			catch (SQLException e) {
				throw new ServletException(); //per debuggare
			}
			if(u == null) {
				//viene inviato un messaggio di errore, si invita a ricompilare il form
			}
			else {
				//generazione del token
			}
		}
	}

}
