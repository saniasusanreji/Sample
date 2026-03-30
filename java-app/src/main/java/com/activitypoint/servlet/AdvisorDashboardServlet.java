package com.activitypoint.servlet;

import com.activitypoint.dao.Database;
import com.activitypoint.model.Activity;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet(name = "AdvisorDashboardServlet", urlPatterns = {"/advisor"})
public class AdvisorDashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null || !"advisor".equalsIgnoreCase((String) session.getAttribute("userRole"))) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String search = request.getParameter("search");
        int selectedStudentId = 0;
        if (request.getParameter("studentId") != null) {
            selectedStudentId = Integer.parseInt(request.getParameter("studentId"));
        }

        List<User> students = new ArrayList<>();
        Map<Integer, Integer> group1 = new HashMap<>();
        Map<Integer, Integer> group2 = new HashMap<>();
        Map<Integer, Integer> group3 = new HashMap<>();
        Map<Integer, Integer> totals = new HashMap<>();

        try (Connection conn = Database.getConnection()) {
            String studentsSql = "SELECT * FROM users WHERE role = 'student'";
            if (search != null && !search.trim().isEmpty()) {
                studentsSql += " AND name LIKE ?";
            }
            try (PreparedStatement stmt = conn.prepareStatement(studentsSql)) {
                if (search != null && !search.trim().isEmpty()) {
                    stmt.setString(1, "%" + search.trim() + "%");
                }
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        User student = new User();
                        student.setId(rs.getInt("id"));
                        student.setName(rs.getString("name"));
                        student.setEnrollmentId(rs.getString("enrollmentId"));
                        students.add(student);
                        group1.put(student.getId(), 0);
                        group2.put(student.getId(), 0);
                        group3.put(student.getId(), 0);
                        totals.put(student.getId(), 0);
                    }
                }
            }

            if (!students.isEmpty()) {
                StringBuilder studentIds = new StringBuilder();
                for (User student : students) {
                    if (studentIds.length() > 0) {
                        studentIds.append(",");
                    }
                    studentIds.append(student.getId());
                }
                String totalsSql = "SELECT studentId, `group`, SUM(points) AS points FROM activities WHERE studentId IN (" + studentIds + ") GROUP BY studentId, `group`";
                try (PreparedStatement stmt = conn.prepareStatement(totalsSql);
                     ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        int studentId = rs.getInt("studentId");
                        int groupId = rs.getInt("group");
                        int points = rs.getInt("points");
                        totals.put(studentId, totals.getOrDefault(studentId, 0) + points);
                        if (groupId == 1) {
                            group1.put(studentId, points);
                        } else if (groupId == 2) {
                            group2.put(studentId, points);
                        } else if (groupId == 3) {
                            group3.put(studentId, points);
                        }
                    }
                }
            }

            if (selectedStudentId == 0 && !students.isEmpty()) {
                selectedStudentId = students.get(0).getId();
            }

            if (selectedStudentId != 0) {
                String activitySql = "SELECT * FROM activities WHERE studentId = ? ORDER BY createdAt DESC";
                try (PreparedStatement stmt = conn.prepareStatement(activitySql)) {
                    stmt.setInt(1, selectedStudentId);
                    try (ResultSet rs = stmt.executeQuery()) {
                        List<Activity> activities = new ArrayList<>();
                        while (rs.next()) {
                            Activity activity = new Activity();
                            activity.setId(rs.getInt("id"));
                            activity.setStudentId(rs.getInt("studentId"));
                            activity.setTitle(rs.getString("title"));
                            activity.setGroupId(rs.getInt("group"));
                            activity.setCategory(rs.getString("category"));
                            activity.setLevel(rs.getInt("level"));
                            activity.setParticipationType(rs.getString("participationType"));
                            activity.setEventType(rs.getString("eventType"));
                            activity.setPoints(rs.getInt("points"));
                            activity.setCertificatePath(rs.getString("certificatePath"));
                            activity.setStatus(rs.getString("status"));
                            activity.setRejectionReason(rs.getString("rejectionReason"));
                            activities.add(activity);
                        }
                        request.setAttribute("activities", activities);
                    }
                }
                String studentSql = "SELECT name, enrollmentId FROM users WHERE id = ?";
                try (PreparedStatement stmt = conn.prepareStatement(studentSql)) {
                    stmt.setInt(1, selectedStudentId);
                    try (ResultSet rs = stmt.executeQuery()) {
                        if (rs.next()) {
                            User selected = new User();
                            selected.setId(selectedStudentId);
                            selected.setName(rs.getString("name"));
                            selected.setEnrollmentId(rs.getString("enrollmentId"));
                            request.setAttribute("selectedStudent", selected);
                        }
                    }
                }
            }
        } catch (Exception e) {
            request.setAttribute("error", "Unable to load advisor dashboard: " + e.getMessage());
        }

        request.setAttribute("students", students);
        request.setAttribute("group1", group1);
        request.setAttribute("group2", group2);
        request.setAttribute("group3", group3);
        request.setAttribute("totals", totals);
        request.setAttribute("selectedStudentId", selectedStudentId);
        request.setAttribute("search", search);
        request.getRequestDispatcher("advisor.jsp").forward(request, response);
    }
}
