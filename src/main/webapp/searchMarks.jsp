<%@ page import="java.util.*,com.sms.dao.*,com.sms.model.*" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Search Marks</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<h2>Search Student Marks</h2>

<form method="get">

Student Name:

<input type="text"
name="name"
required>

<input type="submit"
value="Search">

</form>

<br><br>

<%

String name = request.getParameter("name");

if(name != null){

List<Map<String,Object>> list =
       MarksDAO.searchMarksByName(name);

%>

<table border="1" cellpadding="10">

<tr>
<th>Name</th>
<th>Course</th>
<th>Subject</th>
<th>Marks</th>
</tr>

<%

for(Map<String,Object> row : list){
%>

<tr>
<td><%= row.get("name") %></td>
<td><%= row.get("course") %></td>
<td><%= row.get("subject") %></td>
<td><%= row.get("marks") %></td>
</tr>

<%
}
%>

</table>

<%
}
%>

<br><br>

<a href="dashboard.jsp">Back To Dashboard</a>

</body>
</html>