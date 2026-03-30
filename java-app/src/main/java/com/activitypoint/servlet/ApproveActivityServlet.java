package com.activitypoint.servlet;

import com.activitypoint.dao.Database;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.time.LocalDateTime;

@WebServlet(name = "ApproveActivityServlet", urlPatterns = {"/advisor/approve"})
public class ApproveActivityServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null || !"advisor".equalsIgnoreCase((String) session.getAttribute("userRole"))) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int activityId = Integer.parseInt(request.getParameter("activityId"));
        String status = request.getParameter("status");
        String reason = request.getParameter("rejectionReason");
        String studentId = request.getParameter("studentId");

        try (Connection conn = Database.getConnection()) {
            String sql = "UPDATE activities SET status = ?, rejectionReason = ?, updatedAt = ? WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, status);
                stmt.setString(2, reason != null ? reason.trim() : null);
                stmt.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now()));
                stmt.setInt(4, activityId);
                stmt.executeUpdate();
            }
        } catch (Exception e) {
            request.setAttribute("error", "Unable to update activity: " + e.getMessage());
            request.getRequestDispatcher("advisor").forward(request, response);
            return;
        }

        String target = request.getContextPath() + "/advisor";
        if (studentId != null && !studentId.isEmpty()) {
            target += "?studentId=" + studentId;
        }
        response.sendRedirect(target);
    }
}
