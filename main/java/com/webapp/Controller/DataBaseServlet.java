package com.webapp.Controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;

import com.webapp.Services.TokenBucket;

public abstract class DataBaseServlet extends HttpServlet {
      private static final long serialVersionUID = 1L;

      private TokenBucket<Connection> bucket;

      public void init() throws ServletException {
            try {
                  ServletContext context = getServletContext();
                  String url = context.getInitParameter("dbURL");
                  Class.forName(context.getInitParameter("dbDriver"));

                  bucket = new TokenBucket<>(
                              () -> {
                                    try {
                                          return DriverManager.getConnection(url);
                                    } catch (SQLException e) {
                                          e.printStackTrace();
                                          // throw new UnavailableException("Cannot load database driver!");
                                    }
                                    return null;
                              },
                              connection -> {
                                    try {
                                          connection.close();
                                    } catch (SQLException e) {
                                          System.out.println(
                                                      "impossible to close connection with the db because of unknown error: "
                                                                  + e.getMessage());
                                          e.printStackTrace();
                                          return;
                                    }
                              });
            } catch (ClassNotFoundException e) {
                  e.printStackTrace();
                  throw new UnavailableException("Cannot connect to database!");
            }
      }

      protected Connection getConnection() {
            return bucket.create();
      }

      protected void releaseConnection(Connection connection) {
            bucket.destroy(connection);
      }

      public void destroy() {
            if (bucket != null) {
                  bucket.clear();
            }
      }
}
