package com.webapp.Controller.PlayList;

import java.io.IOException;

import com.webapp.Beans.RequestContext;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/list-playlist-song")
public class ListSongs extends PlayListBaseServlet {
      @Override
      protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
            RequestContext ctx = new RequestContext(req);
            Integer playlistId = -1;

            if (req.getParameter("playlistId") == null) {
                  res.sendError(HttpServletResponse.SC_BAD_REQUEST,"invalid playlist id");
                  return;
            }
            
            try {
                  playlistId = Integer.parseInt(req.getParameter("playlistId"));
            } catch (Exception e) {
                  res.sendError(HttpServletResponse.SC_BAD_REQUEST,"invalid playlist id");
                  return;
            }

            req.setAttribute("songs", service.getSongs(ctx.getUserId(),playlistId));
      }
}
