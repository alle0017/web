package com.webapp.Controller.PlayList;

import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

import java.io.*;

import com.webapp.Beans.RequestContext;

@WebServlet("/create-playlist")
@MultipartConfig
public class Create extends PlayListBaseServlet {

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