package com.example.expense.controllers;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.mindrot.jbcrypt.BCrypt;

import com.example.expense.services.IUserServices;
import com.example.expense.services.impl.UserServicesImpl;

/**
 * Servlet implementation class RegisterControllerServlet
 */
@WebServlet("/register")
public class RegisterControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private IUserServices userServices = new UserServicesImpl();
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//get form data
		String fname = request.getParameter("fullName");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		fname=trimData(fname);
		email=trimData(email);
		password=trimData(password);
		
		if(!email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$") || 
				password.length()<8 || 
				fname.length()<1) {
			
			request.setAttribute("error", "Enter a valid name and email. Password must contain atleat 8 characters");
			
			RequestDispatcher dispatcher = request.getRequestDispatcher("register.jsp");
			dispatcher.forward(request, response);
			
			return;
		}
		
		try {
			//checking for existing user with same email/ username
			if(userServices.searchUserByEmail(email) != null) {
				request.setAttribute("error","An account with this email already exists.");
                request.getRequestDispatcher("/register.jsp").forward(request,response); 
                return;
			}
			
			password = BCrypt.hashpw(password, BCrypt.gensalt(12));
			
			boolean userCreationStatus = userServices.saveUser(fname, email, password);
			
			if(userCreationStatus) {
				//request.setAttribute("success", "Account creatd. Please login");
				/*
				RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp?registered=1");
				dispatcher.forward(request, response);
				*/
				
				response.sendRedirect("login.jsp?registered=1");
			}
			
		}catch(Exception ex) {
			throw new ServletException("Registration failed.", ex); 
		}
	}

	private String trimData(String data) {
		return data==null ? "" : data.trim();
	}
}
