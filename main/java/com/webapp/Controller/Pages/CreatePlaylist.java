package com.webapp.Controller.Pages;

import java.io.IOException;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.webapp.Beans.RequestContext;
import com.webapp.Beans.Song;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Exceptions.DataBaseProcessingException;
import com.webapp.Services.SongService;
import com.webapp.Services.TemplateService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/app/create")
public class CreatePlaylist extends DataBaseServlet {
	private static final long serialVersionUID = 1L;
	private static final String PATH = "playlist-creation";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Map<String, Object> params = new HashMap<>();
		List<Song> songs = new ArrayList<>();
		
		String error = request.getParameter("error");

		Connection connection = getConnection();
		
		try {
			songs = new SongService(connection).getAllSongsFromUser(new RequestContext(request).getUserId());
		} catch (DataBaseProcessingException e) {
			e.printStackTrace();
			if (error == null) {
				error = "Songs could not be displayed due to internal database error";
			} else {
				error = error.concat(" and songs could not be displayed due to internal database error");
			}
		}
		
		params.put("error", error);
		params.put("songs", songs);

		releaseConnection(connection);

		TemplateService.instance(getServletContext()).render(PATH, request, response, params);
	}
}
