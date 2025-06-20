package com.webapp.Controller.PlayList;

import java.io.IOException;
import java.sql.Connection;
import java.util.*;

import com.webapp.Beans.RequestContext;
import com.webapp.Beans.Song;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Services.PlayListService;
import com.webapp.Services.SongService;
import com.webapp.Services.endpoint.Sender;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

/**
 * servlet that returns all songs not contained in specified playlist
 */
@WebServlet("/app/list-user-songs")
public class ListUserSongs extends DataBaseServlet {
      private static final long serialVersionUID = 1L;

      @Override
      protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

            try {

                  RequestContext ctx = new RequestContext(req);               

                  if (ctx.getUserId() == null) {
                        res.sendError(HttpServletResponse.SC_BAD_REQUEST, "invalid user id");
                        return;
                  }

                  Connection connection = getConnection();
                  List<Song> songs = new SongService(connection).getAllSongsFromUser(ctx.getUserId());

                  releaseConnection(connection);

                  new Sender(res).send(songs);
            } catch (IOException e) {
                  e.printStackTrace();
            }

      }
}
