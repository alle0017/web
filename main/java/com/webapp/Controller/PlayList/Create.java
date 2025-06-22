package com.webapp.Controller.PlayList;

import java.io.IOException;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import com.webapp.Beans.RequestContext;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.PlayListService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/app/create-playlist")
@MultipartConfig
public class Create extends DataBaseServlet {
    private static final long serialVersionUID = 1L;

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

                  for (String song : songs) {
                        songIds.add(Integer.parseInt(song));
                  }

                  PlayListService service = new PlayListService(connection);

                  service.create(ctx.getUserId(), playlistName, songIds);

                  res.sendRedirect(req.getContextPath() + "/app/list-playlist-song?playlistId=" + service.getPlaylistIdFromName(ctx.getUserId(), playlistName));
            } catch (Exception e) {
                  res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error in crating the playlist");
            } finally {
                  releaseConnection(connection);
            }
      }
}