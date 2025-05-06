package com.webapp.Controller.PlayList;

import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

import java.io.*;

import com.webapp.Beans.RequestContext;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.PlayListService;

@WebServlet("/create-playlist")
@MultipartConfig
public class Create extends DataBaseServlet {
	private static final long serialVersionUID = 1L;
      private PlayListService service;

      @Override
      public void init() throws ServletException {
            super.init();
            service = new PlayListService(getConnection());
      }

      @Override
      protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

            RequestContext ctx = new RequestContext(req);
            InputStream stream = req.getInputStream();
            String playlistName = req.getParameter("playlistName");

            if (stream == null) {
                  res.sendError(HttpServletResponse.SC_BAD_REQUEST,"invalid list of songs");
                  return;
            }

            if (playlistName == null) {
                  res.sendError(HttpServletResponse.SC_BAD_REQUEST,"invalid playlist name");
                  return;
            }

            try {
                  service.create(ctx.getUserId(), playlistName, req.getInputStream());
            } catch (Exception e) {
                  res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,"Error in crating the playlist");
            }
      }
}