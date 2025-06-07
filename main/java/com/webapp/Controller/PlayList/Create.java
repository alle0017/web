package com.webapp.Controller.PlayList;

import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

import java.io.*;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

import com.webapp.Beans.RequestContext;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.PlayListService;

@WebServlet("/app/create-playlist")
@MultipartConfig
public class Create extends DataBaseServlet {

      @Override
      protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

            RequestContext ctx = new RequestContext(req);
            String playlistName = req.getParameter("playlistName");
            String[] songs = req.getParameterValues("songs");

            if (songs == null || songs.length <= 0) {
                  res.sendError(HttpServletResponse.SC_BAD_REQUEST, "invalid list of songs");
                  return;
            }

            if (playlistName == null || playlistName.isEmpty() || playlistName.length() >= 250) {
                  res.sendError(HttpServletResponse.SC_BAD_REQUEST, "invalid playlist name");
                  return;
            }

            Connection connection = getConnection();
            try {
                  List<Integer> songIds = new ArrayList<>();

                  for (int i = 0; i < songs.length; i++) {
                        songIds.add(Integer.parseInt(songs[i]));
                  }

                  new PlayListService(connection).create(ctx.getUserId(), playlistName, songIds);
                  res.sendRedirect("/app/home");
            } catch (Exception e) {
                  res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error in crating the playlist");
            } finally {
                  releaseConnection(connection);
            }
      }
}