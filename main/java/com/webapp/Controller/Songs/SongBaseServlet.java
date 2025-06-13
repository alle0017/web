package com.webapp.Controller.Songs;

import com.webapp.Controller.DataBaseServlet;
import com.webapp.Dao.FileSystemDao;
import com.webapp.Dao.UserDao;
import com.webapp.Services.SongService;
import jakarta.servlet.ServletException;

public class SongBaseServlet extends DataBaseServlet{
	private static final long serialVersionUID = 1L;
	protected SongService songService;
	protected FileSystemDao fileSystemDao;
	protected UserDao userDao;

	@Override
    public void init() throws ServletException{
    	super.init();
    	songService = new SongService(this.getConnection());
    	fileSystemDao = new FileSystemDao(getServletContext().getRealPath("/uploads"));
    	userDao = new UserDao(this.getConnection());
    }
}
