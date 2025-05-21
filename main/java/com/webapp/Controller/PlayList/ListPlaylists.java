package com.webapp.Controller.PlayList;

import java.io.IOException;
import java.sql.Connection;

import com.webapp.Beans.RequestContext;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.PlayListService;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/app/list-playlists")
public class ListPlaylists extends DataBaseServlet {
      @Override
      protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            RequestContext ctx = new RequestContext(req);
            Connection connection = getConnection();

            req.setAttribute("playlists", new PlayListService(connection).list(ctx.getUserId()));
            releaseConnection(connection);
      }
}
