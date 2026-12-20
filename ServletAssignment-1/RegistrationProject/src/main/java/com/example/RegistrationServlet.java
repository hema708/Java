package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException,IOException {

        String name = request.getParameter("studentName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String course = request.getParameter("course");


        response.setContentType("text/html");

        response.getWriter().println("<h2>Registration Successful</h2>");
        response.getWriter().println("Student Name: " + name + "<br>");
        response.getWriter().println("Email: " + email + "<br>");
        response.getWriter().println("Phone Number: " + phone + "<br>");
        response.getWriter().println("Course: " + course + "<br>");
    }
}