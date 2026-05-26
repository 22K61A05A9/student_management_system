<%@ page import="java.util.*,com.sms.dao.*,com.sms.model.*" %>
<%
if(session.getAttribute("user")==null){
    response.sendRedirect("login.jsp");
    return;
}
%>
<!DOCTYPE html>
<html>
<head>
<title>Search Student</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="header">
    <h1>Search Student</h1>
</div>

<div class="container">

<form method="get">

    Enter Student Name:

    <input type="text"
           name="name"
           placeholder="Enter Name">

    <input type="submit"
           value="Search"
           class="btn">

</form>

<br>

<table border="1">

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Course</th>
</tr>

<%

String name = request.getParameter("name");

if(name != null && !name.trim().equals("")){

    List<Student> list =
            StudentDAO.searchStudents(name);

    for(Student s : list){

%>

<tr>

<td><%=s.getId()%></td>
<td><%=s.getName()%></td>
<td><%=s.getEmail()%></td>
<td><%=s.getCourse()%></td>

</tr>

<%
    }
}
%>

</table>

<br>

<a href="dashboard.jsp">Back to Dashboard</a>

</div>

</body>
</html>