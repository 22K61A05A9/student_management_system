package com.sms.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.sms.dao.StudentDAO;

@WebServlet("/deleteStudent")
public class DeleteStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("DELETE SERVLET CALLED");
        int id = Integer.parseInt(request.getParameter("id"));

        StudentDAO.deleteStudent(id);

        response.sendRedirect("viewStudents.jsp");
    }
}