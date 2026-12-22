package org.ajay.web;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")

public class LoginServlet extends HttpServlet
{
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String userName = request.getParameter("username");
		String passWord = request.getParameter("password");
		
		
		if(userName.equals("ajay") && passWord.equals("ajay123"))
		{
			
//			request.setAttribute("name_key", "Ajay Navghare");
			
			HttpSession session = request.getSession();
			
			session.setAttribute("name_kay", "Ajay Navghare");
			
			RequestDispatcher rd =  request.getRequestDispatcher("/profile.jsp");
			
			rd.forward(request, response);
		}
		
		else {
			
			response.setContentType("text/html");
			RequestDispatcher rd = request.getRequestDispatcher("/login.html");
			
			rd.include(request, response);
			
		}
	}
}
