<%@ page language="java" %>
<%
if(session.getAttribute("user")==null){
    response.sendRedirect("login.jsp");
    return;
}
%>
<html>
<head>
<title>Add Student</title>
</head>

<body>

<script>

function validateForm(){

let email=
document.forms["myForm"]
["email"].value;

let regex=
/^[^\s@]+@[^\s@]+\.[^\s@]+$/;

if(!regex.test(email)){

alert("Invalid Email");

return false;

}

return true;

}

</script>
<h1>Student Management System</h1>

<form action="addStudent" method="post">

Name:
<input type="text" name="name" required>

<br><br>

Email:
<input type="email" name="email" required>

<br><br>

Course:
<input type="text" name="course" required>

<br><br>

<input type="submit" value="Save Student">

</form>

<br>

<a href="viewStudents.jsp">View Students</a>

</body>
</html>