package com.webapp.Controller.PlayList;

import java.io.IOException;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import com.webapp.Beans.RequestContext;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.PlayListService;
import com.webapp.Services.TemplateService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/app/home")
public class ListPlaylists extends DataBaseServlet {
      private static final long serialVersionUID = 1L;
      private static final String homePath = "home";

      @Override
      protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
            RequestContext ctx = new RequestContext(req);
            Connection connection = getConnection();
            Map<String, Object> params = new HashMap<>();

            params.put("playlists", new PlayListService(connection).list(ctx.getUserId()));

            TemplateService.instance(getServletContext()).render(homePath, req, res, params);

            releaseConnection(connection);
      }

      @Override
      protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            doGet(req, resp);
      }
}
