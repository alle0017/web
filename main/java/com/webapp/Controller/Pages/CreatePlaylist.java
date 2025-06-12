package com.webapp.Controller.Pages;

import java.io.IOException;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.TemplateService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/app/create")
public class CreatePlaylist extends DataBaseServlet {
      private static final long serialVersionUID = 1L;
      private static final String PATH = "playlist-creation";

      @Override
      protected void doGet(HttpServletRequest request, HttpServletResponse response)
                  throws ServletException, IOException {
            Map<String, Object> params = new HashMap<>();
            String error = request.getParameter("error");

            if (error != null) {
                  params.put("error", error);
            }

            Connection connection = getConnection();

            releaseConnection(connection);

            TemplateService
                        .instance(getServletContext())
                        .render(PATH, request, response, params);
      }
}
