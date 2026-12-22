<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

		<%
			String myname = (String) session.getAttribute("name_kay");
		%>
	
	
				<h2>Home Page</h2>
		<h3>WELCOME : <%= myname %></h3>
		
		
		<a href="profile.jsp"> Home </a> &nbsp; &nbsp;
		
		<a href ="about-s.jsp">About Us</a>
		
		
</body>
</html>