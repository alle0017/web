package com.webapp.Controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;

public abstract class DataBaseServlet extends HttpServlet {
      private static final long serialVersionUID = 1L;
      
	private Connection connection;
	
	public void init() throws ServletException {
		try {
                  ServletContext context = getServletContext();
                  String url = context.getInitParameter("dbURL");
                  String user = context.getInitParameter("dbUser");
                  String password = context.getInitParameter("dbPw");
                  Class.forName(context.getInitParameter("dbDriver"));
                  connection = DriverManager.getConnection(url, user, password);
            } catch (SQLException e) {
                  e.printStackTrace();
                  throw new UnavailableException("Cannot load database driver!");
            } catch(ClassNotFoundException e) {
                  e.printStackTrace();
                  throw new UnavailableException("Cannot connect to database!");
            }
	}

      protected Connection getConnection() {
            return connection;
      }

      public void destroy() {
		try {
			if (connection != null) {
				connection.close();
			}
		} catch (SQLException e) {
                  System.out.println("impossible to close connection with the db because of unknown error: " + e.getMessage());
                  e.printStackTrace();
                  return;
		}
      }
}
