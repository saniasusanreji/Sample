<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Advisor Dashboard</title>
    <link rel="stylesheet" href="assets/style.css" />
</head>
<body>
<header class="topbar">
    <div>Advisor Dashboard</div>
    <div>
        <a href="logout" class="button small outline">Logout</a>
    </div>
</header>
<div class="advisor-layout">
    <aside class="advisor-panel">
        <form action="advisor" method="get" class="search-form">
            <input type="text" name="search" value="<%= request.getAttribute("search") != null ? request.getAttribute("search") : "" %>" placeholder="Search student" />
            <button type="submit">Search</button>
        </form>
        <div class="student-list">
            <% java.util.List<com.activitypoint.model.User> students = (java.util.List<com.activitypoint.model.User>) request.getAttribute("students");
               Integer selectedId = (Integer) request.getAttribute("selectedStudentId");
               if (students != null) {
                   for (com.activitypoint.model.User student : students) {
            %>
            <a href="advisor?studentId=<%= student.getId() %>" class="student-link <%= selectedId != null && selectedId == student.getId() ? "active" : "" %>">
                <strong><%= student.getName() %></strong>
                <small><%= student.getEnrollmentId() != null ? student.getEnrollmentId() : "No ID" %></small>
            </a>
            <%   }
               }
            %>
        </div>
    </aside>

    <main class="advisor-main">
        <section class="summary-grid">
            <div class="summary-card">
                <h3>Group I</h3>
                <span><%= ((java.util.Map<Integer, Integer>) request.getAttribute("group1")).getOrDefault(selectedId, 0) %> points</span>
            </div>
            <div class="summary-card">
                <h3>Group II</h3>
                <span><%= ((java.util.Map<Integer, Integer>) request.getAttribute("group2")).getOrDefault(selectedId, 0) %> points</span>
            </div>
            <div class="summary-card">
                <h3>Group III</h3>
                <span><%= ((java.util.Map<Integer, Integer>) request.getAttribute("group3")).getOrDefault(selectedId, 0) %> points</span>
            </div>
            <div class="summary-card">
                <h3>Total</h3>
                <span><%= ((java.util.Map<Integer, Integer>) request.getAttribute("totals")).getOrDefault(selectedId, 0) %> points</span>
            </div>
        </section>

        <% com.activitypoint.model.User selectedStudent = (com.activitypoint.model.User) request.getAttribute("selectedStudent");
           java.util.List<com.activitypoint.model.Activity> activities = (java.util.List<com.activitypoint.model.Activity>) request.getAttribute("activities");
        %>
        <section class="table-panel">
            <h2>Student Details</h2>
            <% if (selectedStudent != null) { %>
                <p><strong>Name:</strong> <%= selectedStudent.getName() %></p>
                <p><strong>Enrollment:</strong> <%= selectedStudent.getEnrollmentId() %></p>
            <% } else { %>
                <p>Select a student to view details.</p>
            <% } %>
        </section>

        <section class="table-panel">
            <h2>Submitted Activities</h2>
            <table>
                <thead>
                <tr>
                    <th>Title</th>
                    <th>Group</th>
                    <th>Level</th>
                    <th>Points</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
                </thead>
                <tbody>
                <% if (activities != null && !activities.isEmpty()) {
                       for (com.activitypoint.model.Activity activity : activities) {
                %>
                <tr>
                    <td><%= activity.getTitle() %></td>
                    <td>Group <%= activity.getGroupId() %></td>
                    <td><%= activity.getLevel() == 1 ? "College" : activity.getLevel() == 2 ? "Zonal" : activity.getLevel() == 3 ? "State" : activity.getLevel() == 4 ? "National" : "International" %></td>
                    <td><%= activity.getPoints() %></td>
                    <td><%= activity.getStatus() %></td>
                    <td>
                        <% if ("Pending".equalsIgnoreCase(activity.getStatus())) { %>
                            <form action="advisor/approve" method="post" class="approve-form">
                                <input type="hidden" name="activityId" value="<%= activity.getId() %>" />
                                <input type="hidden" name="studentId" value="<%= selectedId %>" />
                                <select name="status">
                                    <option value="Approved">Approve</option>
                                    <option value="Rejected">Reject</option>
                                </select>
                                <input type="text" name="rejectionReason" placeholder="Reason if rejected" />
                                <button type="submit" class="button small">Save</button>
                            </form>
                        <% } else { %>
                            <span><%= activity.getRejectionReason() != null ? activity.getRejectionReason() : "—" %></span>
                        <% } %>
                    </td>
                </tr>
                <%       }
                   } else {
                %>
                <tr><td colspan="6" class="empty-state">No activities submitted for this student.</td></tr>
                <% } %>
                </tbody>
            </table>
        </section>
    </main>
</div>
</body>
</html>
