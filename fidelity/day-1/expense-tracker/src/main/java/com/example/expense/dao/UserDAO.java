package com.example.expense.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.example.expense.configs.DBConnection;
import com.example.expense.models.User;

public class UserDAO {
	public boolean saveUser(String fullName, String email, String pass) throws SQLException {
		String sql = "INSERT INTO USERS(full_name, email, password_hash) values (?,?,?)";
		
		//try with resources
		try(Connection con = DBConnection.getDBConnection(); PreparedStatement pst = con.prepareStatement(sql)){
			pst.setString(1, fullName);
			pst.setString(2, email);
			pst.setString(3, pass);
			
			int rowsAffected = pst.executeUpdate();
			return rowsAffected == 1;
		}catch(Exception ex) {
			return false;
		}

	}
	
    public User findByEmail(String email) throws SQLException {
        String sql = "SELECT user_id, full_name, email, password_hash FROM users WHERE email=?";
        
        try (Connection c = DBConnection.getDBConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            
        	p.setString(1, email);
            
            try (ResultSet rs = p.executeQuery()) {
                if (rs.next()) {
                	User searchedUser = new User();
                	
                	searchedUser.setUserId(rs.getInt("user_id"));
                	searchedUser.setFullName(rs.getString("full_name"));
                	searchedUser.setEmail(rs.getString("email"));
                	searchedUser.setPasswordHash(rs.getString("password_hash"));
                	
                	return searchedUser;
                }
            }
        }
        return null;
    }	
}
