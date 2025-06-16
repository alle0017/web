package com.webapp.Controller.Pages;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.webapp.Beans.RequestContext;
import com.webapp.Controller.DataBaseServlet;
import com.webapp.Exceptions.DataBaseProcessingException;
import com.webapp.Services.PlayListService;
import com.webapp.Services.SongService;
import com.webapp.Services.TemplateService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/app/create-song-page")
public class CreateSong extends DataBaseServlet {
	private static final long serialVersionUID = 1L;
	private static final String PATH = "song-creation";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestContext ctx = new RequestContext(request);
		Map<String, Object> params = new HashMap<>();

		// put eventual errors
		String error = request.getParameter("error");

		List<String> genres = new ArrayList<>();

		Connection connection = getConnection();

		// put genres to select
		try {
			genres = new SongService(connection).getAllGenres();
		} catch (DataBaseProcessingException e) {
			e.printStackTrace();
			if (error == null) {
				error = "Genres could not be displayed due to internal database error";
			} else {
				error.concat(" and genres could not be displayed due to internal database error");
			}

		}

		params.put("error", error);
		params.put("genres", genres);

		releaseConnection(connection);

		TemplateService.instance(getServletContext()).render(PATH, request, response, params);
	}

}
