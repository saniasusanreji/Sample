package com.activitypoint.servlet;

import com.activitypoint.dao.Database;
import com.activitypoint.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null) {
            request.setAttribute("error", "Please provide email and password.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }

        try (Connection conn = Database.getConnection()) {
            String sql = "SELECT id, name, role FROM users WHERE email = ? AND password = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, email.trim());
                stmt.setString(2, password.trim());
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        User user = new User();
                        user.setId(rs.getInt("id"));
                        user.setName(rs.getString("name"));
                        user.setRole(rs.getString("role"));

                        HttpSession session = request.getSession();
                        session.setAttribute("userId", user.getId());
                        session.setAttribute("userName", user.getName());
                        session.setAttribute("userRole", user.getRole());

                        if ("advisor".equalsIgnoreCase(user.getRole())) {
                            response.sendRedirect(request.getContextPath() + "/advisor");
                        } else {
                            response.sendRedirect(request.getContextPath() + "/student");
                        }
                        return;
                    }
                }
            }
        } catch (Exception e) {
            request.setAttribute("error", "Login failed: " + e.getMessage());
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }

        request.setAttribute("error", "Invalid email or password.");
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
