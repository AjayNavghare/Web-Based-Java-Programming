package org.ajay.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	@SuppressWarnings("unused")
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		try {

			PrintWriter out = response.getWriter();
			String username = request.getParameter("username");
			String password = request.getParameter("password");
			String confirmPassword = request.getParameter("confirmPassword");
			
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection(
			    "jdbc:mysql://localhost:3306/test",
			    "root",
			    "Pass@1211"
			);
			
			PreparedStatement ps = con.prepareStatement("INSERT INTO users(user_name,password) VALUES(?,?)");
			
			ps.setString(1, username);
			ps.setString(2, password);
			int rs = ps.executeUpdate();
			
			if(rs == 0) {
				out.println("Failed to Register..");
			}
			
			else {
				out.println("Successfully Register....");
			}
			
		}
		
		catch(Exception e) {
			
			e.printStackTrace();
			
		}

		
	}

}
