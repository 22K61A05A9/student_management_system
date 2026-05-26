<%@ page import="java.util.*,com.sms.dao.*,com.sms.model.*" %>
<%
if(session.getAttribute("user")==null){
    response.sendRedirect("login.jsp");
    return;
}
%>
<html>
<head>
<title>View Students</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<h1>Student Management System</h1>

<a href="addStudent.jsp">Add Student</a>

<br><br>

<table border="1">

<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Course</th>
<th>Edit</th>
<th>Delete</th>
</tr>

<%
List<Student> list = StudentDAO.getAllStudents();

for(Student s : list){
%>

<tr>

<td><%=s.getId()%></td>
<td><%=s.getName()%></td>
<td><%=s.getEmail()%></td>
<td><%=s.getCourse()%></td>

<td>
<a href="editStudent.jsp?id=<%=s.getId()%>">
Edit
</a>
</td>
<td>
    <a href="deleteStudent?id=<%=s.getId()%>"
       onclick="return confirm('Delete this student?')">
       Delete
    </a>
</td>

</tr>

<%
}
%>

</table>

</body>
</html>