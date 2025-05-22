package com.webapp.Controller.PlayList;

import java.io.IOException;

import com.webapp.Beans.RequestContext;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/list-playlists")
public class ListPlaylists extends PlayListBaseServlet {
      private static final long serialVersionUID = 1L;

	@Override
      protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            RequestContext ctx = new RequestContext(req);

            req.setAttribute("playlists", service.list(ctx.getUserId()));
      }
}
