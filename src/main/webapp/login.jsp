<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="style.css">
<title>Login - SMS</title>
</head>
<body>
<div class="container1">
<div class="card1">

<h2>Admin Login</h2>

<%
String error = request.getParameter("error");
if ("invalid".equals(error)) {
%>
    <p style="color:red;">Invalid username or password.</p>
<%
} else if ("empty".equals(error)) {
%>
    <p style="color:red;">Please fill in all fields.</p>
<%
}
%>

<form action="login" method="post">
Username: <input type="text" name="username" required><br><br>
Password: <input type="password" name="password" required><br><br>
<input type="submit" value="Login" class="btn">
</form>

</div>
</div>
</body>
</html>