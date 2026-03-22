<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%String user = request.getParameter("username"); %>
<h1>WELCOME <%=user %> ADMIN!!!</h1>
<form action = "login">
USER:<input type = "text" name = "user"><br>
PASSWORD:<input type = "text" name = "password"><br>
<input type = "submit" value = "LOGIN">
</form>
</body>
</html>