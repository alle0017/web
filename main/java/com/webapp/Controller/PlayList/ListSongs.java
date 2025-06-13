package com.webapp.Controller.PlayList;

import java.io.IOException;
import java.sql.Connection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.webapp.Beans.RequestContext;
import com.webapp.Beans.Song;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.PlayListService;
import com.webapp.Services.TemplateService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/app/list-playlist-song")
public class ListSongs extends DataBaseServlet {
	private static final long serialVersionUID = 1L;
	private static final String playlistPath = "playlist";

      @Override
      protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
            RequestContext ctx = new RequestContext(req);
            Integer playlistId = -1;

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

            Integer index = 0;
            Connection connection = getConnection();
            PlayListService service = new PlayListService(connection);
            List<Song> songs = service.getSongs(ctx.getUserId(), playlistId);
            List<Song> update = service.getSongsNotInPlaylist(ctx.getUserId(), playlistId);
            Song current = null;

            releaseConnection(connection);

            if (req.getParameter("index") != null) {
                  try {
                        index = Integer.parseInt(req.getParameter("index"));

                        if (index < 0 || index * 5 >= songs.size()) {
                              index = 0;
                        }

                  } catch (Exception e) {
                        e.printStackTrace();
                        index = 0;
                  }
            }

            if (req.getParameter("current") != null) {
                  try {
                        Integer idx = Integer.parseInt(req.getParameter("current"));

                        if (idx >= 0 && idx * 5 < songs.size()) {
                              current = songs.get(idx);
                        }

                  } catch (Exception e) {
                        e.printStackTrace();
                        current = null;
                  }
            }

            Map<String, Object> params = new HashMap<>();

            
            params.put("playlist", service.getPlaylist(ctx.getUserId(), playlistId));
            params.put("songs", songs);
            params.put("index", index);
            params.put("current", current);
            params.put("updates", update);

            TemplateService.instance(getServletContext()).render(playlistPath, req, res, params);
      }
}
