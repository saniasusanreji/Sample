package com.activitypoint.servlet;

import com.activitypoint.dao.Database;
import com.activitypoint.model.Activity;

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

@WebServlet(name = "StudentDashboardServlet", urlPatterns = {"/student"})
public class StudentDashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null || !"student".equalsIgnoreCase((String) session.getAttribute("userRole"))) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int studentId = (Integer) session.getAttribute("userId");
        List<Activity> activities = new ArrayList<>();
        Map<Integer, Integer> groupTotals = new HashMap<>();
        groupTotals.put(1, 0);
        groupTotals.put(2, 0);
        groupTotals.put(3, 0);
        int totalPoints = 0;

        try (Connection conn = Database.getConnection()) {
            String sql = "SELECT * FROM activities WHERE studentId = ? ORDER BY createdAt DESC";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, studentId);
                try (ResultSet rs = stmt.executeQuery()) {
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

                        int groupId = activity.getGroupId();
                        groupTotals.put(groupId, groupTotals.getOrDefault(groupId, 0) + activity.getPoints());
                        totalPoints += activity.getPoints();
                    }
                }
            }
        } catch (Exception e) {
            request.setAttribute("error", "Unable to load activities: " + e.getMessage());
        }

        request.setAttribute("activities", activities);
        request.setAttribute("groupTotals", groupTotals);
        request.setAttribute("totalPoints", totalPoints);
        request.getRequestDispatcher("student.jsp").forward(request, response);
    }
}
