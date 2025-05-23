package com.webapp.Services;

import java.sql.Connection;
import java.sql.SQLException;

import com.webapp.Beans.User;
import com.webapp.Dao.UserDao;
import com.webapp.Exceptions.AutenticationFailedException;
import com.webapp.Exceptions.DataBaseProcessingException;

public class AuthService {
	private final Connection connection;

	public AuthService(Connection connection) {
		this.connection = connection;
	}

	public User autenticate(String username, String password)
			throws AutenticationFailedException, DataBaseProcessingException {
		User user = null;
		UserDao userDao = new UserDao(connection);

		try {
			user = userDao.login(username, password);
		} catch (SQLException e) {
			e.printStackTrace();
			throw new DataBaseProcessingException(e);
		}

		if (user == null) {
			throw new AutenticationFailedException();
		}
		return user;
	}

	public User register(String name, String surname, String username, String password) throws DataBaseProcessingException {
		User user = null;
		UserDao userDao = new UserDao(connection);
		try {
			user = userDao.register(name, surname, username, password);
		} catch (SQLException e) {
			e.printStackTrace();
			throw new DataBaseProcessingException(e);
		}
		return user;
	}

}
