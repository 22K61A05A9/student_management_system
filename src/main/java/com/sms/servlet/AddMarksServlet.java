package com.sms.servlet;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.sms.dao.MarksDAO;
import com.sms.model.Marks;

@WebServlet("/addMarks")
public class AddMarksServlet extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        Marks m = new Marks();

        m.setStudentId(
                Integer.parseInt(
                request.getParameter("studentId")));

        m.setSubject(
                request.getParameter("subject"));

        m.setMarks(
                Integer.parseInt(
                request.getParameter("marks")));

        MarksDAO.addMarks(m);

        response.sendRedirect("viewMarks.jsp");
    }
}