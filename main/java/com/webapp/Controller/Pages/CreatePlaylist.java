package com.webapp.Controller.Pages;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.webapp.Beans.RequestContext;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.TemplateService;
import java.sql.Connection;

@WebServlet("/app/create")
public class CreatePlaylist extends DataBaseServlet {
      private static final long serialVersionUID = 1L;
      private static final String PATH = "playlist-creation";

      protected void doGet(HttpServletRequest request, HttpServletResponse response)
                  throws ServletException, IOException {
            Map<String, Object> params = new HashMap<>();
            String error = request.getParameter("error");

            if (error != null) {
                  params.put("error", error);
            }

            Connection connection = getConnection();

            // params.put("songs", new SongService(connection).getSongs(new
            // RequestContext(request).getUserId()));

            releaseConnection(connection);

            TemplateService
                        .instance(getServletContext())
                        .render(PATH, request, response, params);
      }
}
