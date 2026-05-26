<%@ page import="java.util.*,com.sms.*,com.sms.dao.*" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Marks</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<h2>Student Marks</h2>

<table border="1" cellpadding="10p">

<tr>
    <th>ID</th>
    <th>Student Name</th>
    <th>Course</th>
    <th>Subject</th>
    <th>Marks</th>
    <th>Grade</th>
    <th>Edit</th>
    <th>Delete</th>
</tr>

<%
List<Map<String,Object>> list =
        MarksDAO.getStudentMarks();

for(Map<String,Object> row : list){
%>

<tr>

    <td><%= row.get("id") %></td>

    <td><%= row.get("name") %></td>

    <td><%= row.get("course") %></td>

    <td><%= row.get("subject") %></td>

    <td><%= row.get("marks") %></td>
    <%
int marks = (Integer)row.get("marks");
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

<td><%= grade %></td>

    <td>
        <a href="editMarks.jsp?id=<%= row.get("id") %>">
            Edit
        </a>
    </td>

    <td>
        <a href="deleteMarks?id=<%= row.get("id") %>"
           onclick="return confirm('Delete this marks record?');">
            Delete
        </a>
    </td>

</tr>


<%
}
%>

</table>

<br><br>

<a href="dashboard.jsp">Back To Dashboard</a>

</body>
</html>