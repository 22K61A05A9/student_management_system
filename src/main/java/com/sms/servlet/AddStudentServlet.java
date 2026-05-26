package com.sms.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name   = request.getParameter("name");
        String email  = request.getParameter("email");
        String course = request.getParameter("course");

        // Input validation
        if (name == null || name.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            course == null || course.trim().isEmpty()) {
            response.sendRedirect("addStudent.jsp?error=empty");
            return;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
            response.sendRedirect("addStudent.jsp?error=invalidemail");
            return;
        }

        if (StudentDAO.emailExists(email.trim())) {
            response.sendRedirect("addStudent.jsp?error=duplicate");
            return;
        }

        Student s = new Student();
        s.setName(name.trim());
        s.setEmail(email.trim());
        s.setCourse(course.trim());

        StudentDAO.addStudent(s);
        response.sendRedirect("viewStudents.jsp?success=added");
    }
}