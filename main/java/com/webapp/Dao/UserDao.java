package com.webapp.Dao;

import jakarta.servlet.annotation.WebServlet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.webapp.Beans.User;

/**
 * Servlet implementation class UserDAO
 */
@WebServlet("/UserDAO")
public class UserDao{
	private static final String autenticate = 
			"SELECT username, password, id" +
			"FROM users" +
			"WHERE username = ? AND password = ?";
	
	private Connection connection;
	
	
    public UserDao(Connection connection) {
        super();
        this.connection=connection;
    }
    
    public User login(String username , String password) throws SQLException{
    	PreparedStatement query = connection.prepareStatement(autenticate);
    	query.setString(1, username);
    	query.setString(2, password);
    	ResultSet result = query.executeQuery();
    	
    	if(!result.isBeforeFirst()) {//result empty (user not autenticated)
    		return null;
    	}
    	else {
    		User user = new User();
    		result.next();
    		user.setId(result.getInt("id"));
    		user.setUsername(result.getString("username"));
    		return user;
    	}
    	
    }

}
