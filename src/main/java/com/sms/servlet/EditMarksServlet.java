package com.sms.servlet;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.sms.dao.MarksDAO;
import com.sms.model.Marks;

@WebServlet("/editMarks")
public class EditMarksServlet extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        Marks m = new Marks();

        m.setId(
                Integer.parseInt(
                request.getParameter("id")));

        m.setSubject(
                request.getParameter("subject"));

        m.setMarks(
                Integer.parseInt(
                request.getParameter("marks")));

        MarksDAO.updateMarks(m);

        response.sendRedirect("viewMarks.jsp");
    }
}