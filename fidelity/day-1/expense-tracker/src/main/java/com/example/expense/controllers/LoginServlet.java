package com.example.expense.controllers;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.mindrot.jbcrypt.BCrypt;

import com.example.expense.models.User;
import com.example.expense.services.IUserServices;
import com.example.expense.services.impl.UserServicesImpl;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private IUserServices userServices = new UserServicesImpl();
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	       String email=request.getParameter("email").trim().toLowerCase();
	       String password=request.getParameter("password");
	       
	       try {
	    	   User searchedUser = userServices.searchUserByEmail(email);
	    	  	    	   
	    	   if(searchedUser != null && BCrypt.checkpw(password, searchedUser.getPasswordHash())) {
	    	        HttpSession oldSession=request.getSession(false); 
	                if(oldSession != null) 
	                	oldSession.invalidate();
	                
	                HttpSession newSession = request.getSession(true);
	                request.changeSessionId();
	                
	                newSession.setAttribute("userId",searchedUser.getUserId());
	                newSession.setAttribute("displayName",searchedUser.getFullName());
	                
	                response.sendRedirect(request.getContextPath()+"/dashboard.jsp");
	            } else {
	                request.setAttribute("error","Email or password is incorrect.");
	                request.getRequestDispatcher("/login.jsp").forward(request,response);
	            }
	        } catch(Exception e) { 
	        	throw new ServletException("Login failed.",e); 
	        }
	       }
}
