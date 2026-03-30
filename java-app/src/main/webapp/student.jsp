<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Student Dashboard</title>
    <link rel="stylesheet" href="assets/style.css" />
</head>
<body>
<header class="topbar">
    <div>Student Dashboard</div>
    <div>
        <a href="addActivity" class="button small">Add New Activity</a>
        <a href="logout" class="button small outline">Logout</a>
    </div>
</header>
<div class="dashboard-shell">
    <% java.util.Map<Integer, Integer> groupTotals = (java.util.Map<Integer, Integer>) request.getAttribute("groupTotals");
       if (groupTotals == null) {
           groupTotals = new java.util.HashMap<>();
           groupTotals.put(1, 0);
           groupTotals.put(2, 0);
           groupTotals.put(3, 0);
       }
       int totalPoints = request.getAttribute("totalPoints") != null ? (Integer) request.getAttribute("totalPoints") : 0;
    %>
    <section class="summary-grid">
        <div class="summary-card <%= (groupTotals.getOrDefault(1, 0) >= 40) ? "complete" : "incomplete" %>">
            <h3>Group I</h3>
            <span><%= groupTotals.getOrDefault(1, 0) %> points</span>
            <p>Target: 40</p>
        </div>
        <div class="summary-card <%= (groupTotals.getOrDefault(2, 0) >= 40) ? "complete" : "incomplete" %>">
            <h3>Group II</h3>
            <span><%= groupTotals.getOrDefault(2, 0) %> points</span>
            <p>Target: 40</p>
        </div>
        <div class="summary-card <%= (groupTotals.getOrDefault(3, 0) >= 40) ? "complete" : "incomplete" %>">
            <h3>Group III</h3>
            <span><%= groupTotals.getOrDefault(3, 0) %> points</span>
            <p>Target: 40</p>
        </div>
        <div class="summary-card <%= (totalPoints >= 120 && groupTotals.getOrDefault(1, 0) >= 40 && groupTotals.getOrDefault(2, 0) >= 40 && groupTotals.getOrDefault(3, 0) >= 40) ? "complete" : "incomplete" %>">
            <h3>Total Points</h3>
            <span><%= totalPoints %></span>
            <p>Goal: 120 total and 40 per group</p>
        </div>
    </section>

    <section class="table-panel">
        <h2>Your Activities</h2>
        <table>
            <thead>
            <tr>
                <th>Title</th>
                <th>Group</th>
                <th>Category</th>
                <th>Level</th>
                <th>Type</th>
                <th>Points</th>
                <th>Status</th>
            </tr>
            </thead>
            <tbody>
            <% java.util.List<com.activitypoint.model.Activity> activities = (java.util.List<com.activitypoint.model.Activity>) request.getAttribute("activities");
               if (activities != null && !activities.isEmpty()) {
                   for (com.activitypoint.model.Activity activity : activities) {
            %>
            <tr>
                <td><%= activity.getTitle() %></td>
                <td>Group <%= activity.getGroupId() %></td>
                <td><%= activity.getCategory() %></td>
                <td><%= activity.getLevel() == 1 ? "College" : activity.getLevel() == 2 ? "Zonal" : activity.getLevel() == 3 ? "State" : activity.getLevel() == 4 ? "National" : "International" %></td>
                <td><%= activity.getParticipationType() %> / <%= activity.getEventType() %></td>
                <td><%= activity.getPoints() %></td>
                <td><%= activity.getStatus() %></td>
            </tr>
            <%       }
               } else {
            %>
            <tr><td colspan="7" class="empty-state">No activities submitted yet.</td></tr>
            <% } %>
            </tbody>
        </table>
    </section>
</div>
</body>
</html>
