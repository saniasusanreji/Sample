<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Add New Activity</title>
    <link rel="stylesheet" href="assets/style.css" />
</head>
<body>
<header class="topbar">
    <div>Add New Activity</div>
    <div>
        <a href="student" class="button small outline">Back</a>
        <a href="logout" class="button small outline">Logout</a>
    </div>
</header>
<div class="form-shell">
    <form action="addActivity" method="post" enctype="multipart/form-data">
        <label>Activity Title</label>
        <input type="text" name="title" required />

        <label>Select Group</label>
        <select name="group" required>
            <option value="1">Group I</option>
            <option value="2">Group II</option>
            <option value="3">Group III</option>
        </select>

        <label>Category</label>
        <input type="text" name="category" placeholder="Competition / Workshop / Event" required />

        <label>Select Level</label>
        <select name="level" required>
            <option value="1">College</option>
            <option value="2">Zonal</option>
            <option value="3">State</option>
            <option value="4">National</option>
            <option value="5">International</option>
        </select>

        <label>Participation Type</label>
        <select name="participationType" required>
            <option value="Participated">Participated</option>
            <option value="Winner">Winner</option>
        </select>

        <label>Event Type</label>
        <select name="eventType" required>
            <option value="Individual">Individual</option>
            <option value="Group">Group</option>
        </select>

        <label>Certificate Upload</label>
        <input type="file" name="certificate" accept="application/pdf,image/png,image/jpeg" />

        <button type="submit">Submit Activity</button>
    </form>
    <div class="message error">
        <% if (request.getAttribute("error") != null) { %>
            <p><%= request.getAttribute("error") %></p>
        <% } %>
    </div>
</div>
</body>
</html>
