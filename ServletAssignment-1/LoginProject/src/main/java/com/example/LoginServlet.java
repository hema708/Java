package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username.equals("admin") && password.equals("1234")) {

            response.sendRedirect("welcome");

        } else {

            response.setContentType("text/html");

            response.getWriter().println(
                "<h2>Invalid Username or Password!</h2>"
            );

            response.getWriter().println(
                "<a href='login.html'>Try Again</a>"
            );
        }
    }
}