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
import com.webapp.Services.endpoint.Reader;
import com.google.gson.reflect.TypeToken;

@WebServlet("/app/reorder")
public class Reorder extends DataBaseServlet {
      private static final long serialVersionUID = 1L;

      @Override
      protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

            RequestContext ctx = new RequestContext(req);
            Integer playlistId = -1;
            List<Integer> songs = null;

            if (req.getParameter("playlistId") == null) {
                  res.sendError(HttpServletResponse.SC_BAD_REQUEST, "invalid playlist id");
                  return;
            }
            try {
                  playlistId = Integer.parseInt(req.getParameter("playlistId"));
            } catch (Exception e) {
                  res.sendError(HttpServletResponse.SC_BAD_REQUEST, "invalid playlist id");
                  return;
            }

            songs = new Reader<Integer>(req).readAs(new TypeToken<List<Integer>>() {
            });

            Connection connection = getConnection();

            try {
                  new PlayListService(connection).reorder(ctx.getUserId(), playlistId, songs);
            } catch (Exception e) {
                  res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error in crating the playlist");
                  e.printStackTrace();
            } finally {
                  releaseConnection(connection);
            }
      }
}
