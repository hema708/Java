package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CourseServlet")
public class CourseServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session != null) {

            String course = (String) session.getAttribute("course");

            out.println("<html><body>");
            out.println("<h2>Selected Course</h2>");
            out.println("<p>Your Course is: " + course + "</p>");

            out.println("<a href='ProfileServlet'>Back to Profile</a><br><br>");
            out.println("<a href='LogoutServlet'>Logout</a>");

            out.println("</body></html>");

        } else {
            out.println("<h2>Session Expired. Please Register Again.</h2>");
        }
    }
}