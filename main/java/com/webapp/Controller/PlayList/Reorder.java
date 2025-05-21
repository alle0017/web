package com.webapp.Controller.PlayList;

import java.io.*;
import java.sql.Connection;
import java.util.*;

import com.webapp.Beans.RequestContext;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.PlayListService;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/app/reorder-playlist")
public class Reorder extends DataBaseServlet {
      @Override
      protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

            RequestContext ctx = new RequestContext(req);
            Integer playlistId = -1;
            String[] songsParam = req.getParameterValues("songs");
            List<Integer> songs = new ArrayList<>();

            if (req.getParameter("playlistId") == null) {
                  res.sendError(HttpServletResponse.SC_BAD_REQUEST, "invalid playlist id");
                  return;
            }

            if (songsParam == null) {
                  res.sendError(HttpServletResponse.SC_BAD_REQUEST, "invalid order");
                  return;
            }

            try {
                  playlistId = Integer.parseInt(req.getParameter("playlistId"));

                  for (int i = 0; i < songsParam.length; i++) {
                        songs.add(Integer.parseInt(songsParam[i]));
                  }
            } catch (Exception e) {
                  res.sendError(HttpServletResponse.SC_BAD_REQUEST, "invalid playlist id");
                  return;
            }

            Connection connection = getConnection();

            try {
                  new PlayListService(connection).reorder(ctx.getUserId(), playlistId, songs);
            } catch (Exception e) {
                  res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error in crating the playlist");
                  System.out.println(e.getMessage());
                  e.printStackTrace();
            } finally {
                  releaseConnection(connection);
            }
      }
}
