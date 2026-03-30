package com.activitypoint.servlet;

import com.activitypoint.dao.Database;
import com.activitypoint.util.PointCalculator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.time.LocalDateTime;

@WebServlet(name = "AddActivityServlet", urlPatterns = {"/addActivity"})
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 5 * 1024 * 1024, maxRequestSize = 10 * 1024 * 1024)
public class AddActivityServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null || !"student".equalsIgnoreCase((String) session.getAttribute("userRole"))) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        request.getRequestDispatcher("add_activity.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null || !"student".equalsIgnoreCase((String) session.getAttribute("userRole"))) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int studentId = (Integer) session.getAttribute("userId");
        request.setCharacterEncoding("UTF-8");

        String title = request.getParameter("title");
        int group = Integer.parseInt(request.getParameter("group"));
        String category = request.getParameter("category");
        int level = Integer.parseInt(request.getParameter("level"));
        String participationType = request.getParameter("participationType");
        String eventType = request.getParameter("eventType");
        Part certificatePart = request.getPart("certificate");

        String filename = null;
        if (certificatePart != null && certificatePart.getSize() > 0) {
            String uploadsDir = getServletContext().getRealPath("/uploads");
            File uploadsFolder = new File(uploadsDir);
            if (!uploadsFolder.exists()) {
                uploadsFolder.mkdirs();
            }
            filename = System.currentTimeMillis() + "_" + certificatePart.getSubmittedFileName();
            certificatePart.write(new File(uploadsFolder, filename).getAbsolutePath());
        }

        int points = PointCalculator.calculatePoints(level, participationType, eventType);

        try (Connection conn = Database.getConnection()) {
            String sql = "INSERT INTO activities (studentId, title, `group`, category, `level`, participationType, eventType, points, certificatePath, status, createdAt, updatedAt) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, 'Pending', ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, studentId);
                stmt.setString(2, title);
                stmt.setInt(3, group);
                stmt.setString(4, category);
                stmt.setInt(5, level);
                stmt.setString(6, participationType);
                stmt.setString(7, eventType);
                stmt.setInt(8, points);
                stmt.setString(9, filename);
                stmt.setTimestamp(10, Timestamp.valueOf(LocalDateTime.now()));
                stmt.setTimestamp(11, Timestamp.valueOf(LocalDateTime.now()));
                stmt.executeUpdate();
            }
        } catch (Exception e) {
            request.setAttribute("error", "Unable to save activity: " + e.getMessage());
            request.getRequestDispatcher("add_activity.jsp").forward(request, response);
            return;
        }

        response.sendRedirect(request.getContextPath() + "/student");
    }
}
