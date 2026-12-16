package org.ajay.web;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")

public class LoginServlet extends HttpServlet
{
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String userName = request.getParameter("username");
		String passWord = request.getParameter("password");
		
		
		if(userName.equals("ajay") && passWord.equals("ajay123"))
		{
			RequestDispatcher rd =  request.getRequestDispatcher("/profile.jsp");
			
			rd.forward(request, response);
		}
		
		else {
			
			RequestDispatcher rd = request.getRequestDispatcher("/login.html");
			
			rd.forward(request, response);
			
		}
	}
}
