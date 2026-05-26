<%
if(session.getAttribute("user")==null){
response.sendRedirect("login.jsp");
return;
}
%>

<!DOCTYPE html>
<html>
<head>
<title>Add Marks</title>
<link rel="stylesheet" href="css/style.css">
</head>

<body>

<h2>Add Student Marks</h2>

<form action="addMarks" method="post">

Student ID:

<input type="number"
name="studentId"
required>

<br><br>

Subject:

<input type="text"
name="subject"
required>

<br><br>

Marks:

<input type="number"
name="marks"
required>

<br><br>

<input type="submit"
value="Save Marks">

</form>

</body>
</html>