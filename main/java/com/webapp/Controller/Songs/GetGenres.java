package com.webapp.Controller.Songs;

import java.io.IOException;
import java.sql.Connection;

import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.SongService;
import com.webapp.Services.endpoint.Sender;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/app/get-genres")
public class GetGenres extends DataBaseServlet {
      private static final long serialVersionUID = 1L;

      protected void doGet(HttpServletRequest request, HttpServletResponse response)
                  throws ServletException, IOException {

            // response.setContentType("application/json");
            
            Connection connection = getConnection();
            new Sender(response).send(new SongService(connection).getAllGenres());
            releaseConnection(connection);

      }
}
