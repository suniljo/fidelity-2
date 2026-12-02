package com.example.expense.services.impl;

import com.example.expense.dao.UserDAO;
import com.example.expense.models.User;
import com.example.expense.services.IUserServices;

public class UserServicesImpl implements IUserServices {
	private UserDAO userDao =  new UserDAO();
	
	@Override
	public boolean saveUser(String fullName, String email, String pass) throws Exception {
		boolean userRegistrationStatus = userDao.saveUser(fullName, email, pass);
		return userRegistrationStatus;
	}

	@Override
	public User searchUserByEmail(String email) throws Exception {
		return userDao.findByEmail(email);
	}

}
