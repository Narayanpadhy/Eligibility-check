<%@page import="jakarta.security.auth.message.callback.PrivateKeyCallback.Request"%>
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
	String name=(String)request.getParameter("name");
	String age=(String)request.getParameter("age");
	String country=(String)request.getParameter("country");
	String adhar=(String)request.getAttribute("adhar");
	String data=(String)request.getAttribute("message");

	%>
	<h3>name : <%=name %></h3>
	<h3>age :<%=age %></h3>
	<h3>country :<%=country %></h3>
	
	
</body>
</html>