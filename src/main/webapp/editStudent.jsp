<%@ page import="com.sms.dao.*,com.sms.model.*" %>

<%
int id =
Integer.parseInt(request.getParameter("id"));

Student s =
StudentDAO.getStudentById(id);
%>

<html>
<head>
<title>Edit Student</title>
</head>

<body>

<h1>Edit Student</h1>

<form action="updateStudent" method="post">

<input type="hidden"
name="id"
value="<%=s.getId()%>">

Name:

<input type="text"
name="name"
value="<%=s.getName()%>">

<br><br>

Email:

<input type="text"
name="email"
value="<%=s.getEmail()%>">

<br><br>

Course:

<input type="text"
name="course"
value="<%=s.getCourse()%>">

<br><br>

<input type="submit"
value="Update Student">

</form>

</body>
</html>