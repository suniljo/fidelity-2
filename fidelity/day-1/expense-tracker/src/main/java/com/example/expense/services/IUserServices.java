package com.example.expense.services;

import com.example.expense.models.User;

public interface IUserServices {
	public boolean saveUser(String fullName, String email, String pass) throws Exception;
	public User searchUserByEmail(String email) throws Exception;
}
