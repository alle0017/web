package com.webapp.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.webapp.Beans.User;

public class UserDao {
	private static final String loginQuery = "SELECT username, password, id\n" +
			"FROM users\n" +
			"WHERE username = ? AND password = ?";

	private static final String usernameExistsQuery = "SELECT username\n" +
			"FROM users\n" +
			"WHERE username = ?\n";

	private static final String registerQuery = "INSERT INTO users (name, surname, username, password)\n" +
			"VALUES (?,?,?,?)";
	
	private static final String logoutQuery = "DELETE FROM users " +
			"WHERE id = ?";

	private Connection connection;

	public UserDao(Connection connection) {
		super();
		this.connection = connection;
	}

	public User login(String username, String password) throws SQLException {
		PreparedStatement query = connection.prepareStatement(loginQuery);
		query.setString(1, username);
		query.setString(2, password);
		ResultSet result = query.executeQuery();

		if (!result.isBeforeFirst()) {// result empty (user not autenticated)
			query.close();
			return null;
		} else {
			User user = new User();
			result.next();
			user.setId(result.getInt("id"));
			user.setUsername(result.getString("username"));
			query.close();
			return user;
		}

	}

	// made with autocommit(true)
	public User register(String name, String surname, String username, String password) throws SQLException {
		User user = null;
		PreparedStatement query = connection.prepareStatement(usernameExistsQuery);
		query.setString(1, username);
		ResultSet result = query.executeQuery();
		
		if (!result.isBeforeFirst()) {// result empty (user not autenticated)
			
			query.close();
			
			// insert new data into database
			query = connection.prepareStatement(registerQuery);
			query.setString(1, name);
			query.setString(2, surname);
			query.setString(3, username);
			query.setString(4, password);
			query.executeUpdate();
		}

		// after inserting data (or if data is already present), we can obtain the User
		// with its id
		query.close();
		query = connection.prepareStatement(loginQuery);
		query.setString(1, username);
		query.setString(2, password);
		result = query.executeQuery();
		result.next();
		user = new User();
		user.setId(result.getInt("id"));
		user.setUsername(result.getString("username"));

		query.close();
		return user;
	}
	
	public boolean logout (int id) throws SQLException{
		PreparedStatement query = connection.prepareStatement(logoutQuery);
		query.setInt(1, id);
		query.executeUpdate();
		query.close();
		return true;
	}
}
