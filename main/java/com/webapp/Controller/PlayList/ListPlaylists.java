package com.webapp.Controller.PlayList;

import java.io.IOException;
import java.sql.Connection;

import com.webapp.Beans.RequestContext;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.PlayListService;
import com.webapp.Services.endpoint.Sender;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/app/list-playlist")
public class ListPlaylists extends DataBaseServlet {

      private static final long serialVersionUID = 1L;

	@Override
      protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
            RequestContext ctx = new RequestContext(req);
            Connection connection = getConnection();

            new Sender(res).send(new PlayListService(connection).list(ctx.getUserId()));
            releaseConnection(connection);
      }

      @Override
      protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            doGet(req, resp);
      }
}
