package com.sms.servlet;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

@WebServlet("/updateStudent")
public class UpdateStudentServlet extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        Student s = new Student();

        s.setId(
                Integer.parseInt(
                        request.getParameter("id")));

        s.setName(request.getParameter("name"));
        s.setEmail(request.getParameter("email"));
        s.setCourse(request.getParameter("course"));

        StudentDAO.updateStudent(s);

        response.sendRedirect("viewStudents.jsp");
    }
}