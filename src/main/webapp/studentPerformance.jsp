<%@ page import="java.util.*,com.sms.*,com.sms.dao.*" %>

<%
if(session.getAttribute("user")==null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Student Performance</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

<h2>Student Performance Report</h2>

<table border="1" cellpadding="10">

<tr>
    <th>Name</th>
    <th>Course</th>
    <th>Subject</th>
    <th>Marks</th>
    <th>Grade</th>
</tr>

<%

List<Map<String,Object>> list =
        MarksDAO.getPerformanceReport();

for(Map<String,Object> row : list){

int marks =
        (Integer)row.get("marks");

String grade;

if(marks >= 90)
    grade = "A";

else if(marks >= 75)
    grade = "B";

else if(marks >= 50)
    grade = "C";

else
    grade = "D";

%>

<tr>

<td><%= row.get("name") %></td>

<td><%= row.get("course") %></td>

<td><%= row.get("subject") %></td>

<td><%= marks %></td>

<td><%= grade %></td>

</tr>

<%
}
%>

</table>

<br><br>

<a href="dashboard.jsp">
Back To Dashboard
</a>

</body>
</html>