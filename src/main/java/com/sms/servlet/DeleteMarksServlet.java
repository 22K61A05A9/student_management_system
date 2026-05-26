package com.sms.servlet;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.sms.dao.MarksDAO;

@WebServlet("/deleteMarks")
public class DeleteMarksServlet extends HttpServlet {

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int id =
                Integer.parseInt(
                request.getParameter("id"));

        MarksDAO.deleteMarks(id);

        response.sendRedirect("viewMarks.jsp");
    }
}