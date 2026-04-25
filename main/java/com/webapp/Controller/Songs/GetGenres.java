package com.webapp.Controller.Songs;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Exceptions.DataBaseProcessingException;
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

            List<String> genres = null;
            Connection connection = getConnection();
            try {
                  genres = new SongService(connection).getAllGenres();

            } catch (DataBaseProcessingException e) {
                  response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                              "Database could not retrieve genres");
            }

            new Sender(response).send(genres);
            releaseConnection(connection);

      }
}
