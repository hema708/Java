package com.crud;


import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        int id = Integer.parseInt(request.getParameter("id"));

        String action = request.getParameter("action");

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student_db2",
                    "root",
                    "Hema@2006");

            if (action.equals("Search")) {

                String sql = "SELECT * FROM student WHERE id=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, id);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    out.println("<h2>Student Details</h2>");

                    out.println("Student ID: " + rs.getInt("id") + "<br>");
                    out.println("Name: " + rs.getString("name") + "<br>");
                    out.println("Email: " + rs.getString("email") + "<br>");
                    out.println("Course: " + rs.getString("course") + "<br>");

                } else {

                    out.println("<h2>Student Not Found!</h2>");

                }

            }

            else if (action.equals("Update")) {

                String name = request.getParameter("name");
                String email = request.getParameter("email");
                String course = request.getParameter("course");

                String sql = "UPDATE student SET name=?, email=?, course=? WHERE id=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, course);
                ps.setInt(4, id);

                int result = ps.executeUpdate();

                if (result > 0) {

                    out.println("<h2>Student Updated Successfully!</h2>");

                } else {

                    out.println("<h2>Student Not Found. Update Failed!</h2>");

                }

            }

            else if (action.equals("Delete")) {

                String sql = "DELETE FROM student WHERE id=?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, id);

                int result = ps.executeUpdate();

                if (result > 0) {

                    out.println("<h2>Student Deleted Successfully!</h2>");

                } else {

                    out.println("<h2>Student Not Found. Delete Failed!</h2>");

                }

            }

            con.close();

        } catch (Exception e) {

            out.println("<h2>Error Occurred!</h2>");
            out.println(e.getMessage());

        }
    }
}