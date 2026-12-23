package com.servlet;


import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session != null) {

            String id = (String) session.getAttribute("id");
            String name = (String) session.getAttribute("name");
            String course = (String) session.getAttribute("course");

            out.println("<html><body>");
            out.println("<h2>Student Profile</h2>");

            out.println("<p>Student ID: " + id + "</p>");
            out.println("<p>Student Name: " + name + "</p>");
            out.println("<p>Course: " + course + "</p>");

            out.println("<a href='CourseServlet'>View Course</a><br><br>");
            out.println("<a href='LogoutServlet'>Logout</a>");

            out.println("</body></html>");

        } else {
            out.println("<h2>Session Expired. Please Register Again.</h2>");
        }
    }
}