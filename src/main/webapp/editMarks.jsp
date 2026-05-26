<%@ page import="com.sms.dao.*,com.sms.model.*" %>
<%
int id =
Integer.parseInt(request.getParameter("id"));

Marks m =
MarksDAO.getMarksById(id);
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Marks</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<h2>Edit Marks</h2>

<form action="editMarks" method="post">

<input type="hidden"
name="id"
value="<%=m.getId()%>">

Subject:

<input type="text"
name="subject"
value="<%=m.getSubject()%>">

<br><br>

Marks:

<input type="number"
name="marks"
value="<%=m.getMarks()%>">

<br><br>

<input type="submit"
value="Update Marks">

</form>

</body>
</html>