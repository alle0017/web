package com.webapp.Controller.Songs;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import com.webapp.Beans.RequestContext;
import com.webapp.Beans.Song;
import com.webapp.Exceptions.DataBaseProcessingException;
import com.webapp.Exceptions.SongNotFoundException;
import com.webapp.Services.TemplateService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/* todo: assign path for error handling*/

@WebServlet("/app/show-song")
public class ShowSong extends SongBaseServlet{
    private static final long serialVersionUID = 1L;
    private static final String pagePath = "display-song";

    @Override
    public void init() throws ServletException {
        super.init();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException{

        RequestContext ctx = new RequestContext(request);
        
        int songId;

        if (request.getParameter("songId") == null) {
              response.sendRedirect(request.getContextPath()
                          + "/?error=Invalid song id");
              return;
        }

        try {
              songId = Integer.parseInt(request.getParameter("songId"));
        } catch (Exception e) {
              response.sendRedirect(request.getContextPath()
                          + "/?error=Invalid song id");
              return;
        }

        try {
            // get song info
            Song song = songService.getSongInfo(ctx.getUserId(), songId);
            String genre = songService.getGenre(song.getGenre());

            Map<String, Object> params = new HashMap<>();
            params.put("song", song);
            params.put("genre", genre);

            // send song info to template service
            TemplateService.instance(getServletContext()).render(pagePath, request, response, params);


        } catch (DataBaseProcessingException e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath()
                    + "/?error=Internal database exception when requesting song info to database");

        } catch (SongNotFoundException e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath()
                    + "/?error=Error: song not found");
        }


    }


}
