<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.sms.dao.StudentDAO" %>
<%@ page import="com.sms.dao.MarksDAO" %>
<%
if(session.getAttribute("user")==null){
response.sendRedirect("login.jsp");
}
%>

<html>
<head>
<link rel="stylesheet" href="style.css">
</head>

<body>

<div class="header">
<h1>Student Management System</h1>
</div>

<div class="container">

<div class="nav">

<a href="addStudent.jsp">
Add Student
</a>

<a href="viewStudents.jsp">
View Students
</a>

<a href="searchStudent.jsp">
Search Student
</a>
<a href="viewMarks.jsp">
    View Marks
</a>
<a href="addMarks.jsp"
class="card">
Add Marks
</a>
<a href="searchMarks.jsp">
Search Marks
</a>
<a href="studentPerformance.jsp">
Performance Report
</a>

<a href="logout">
Logout
</a>

</div>
<div class="stats-container">

    <div class="card">
        <h3>Total Students</h3>
        <h1><%= StudentDAO.getTotalStudents() %></h1>
    </div>

    <div class="card">
        <h3>Total Marks Records</h3>
        <h1><%= MarksDAO.getTotalMarksRecords() %></h1>
    </div>

</div>
</div>

</body>
</html>