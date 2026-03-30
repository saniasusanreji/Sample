<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Activity Point Login</title>
    <link rel="stylesheet" href="assets/style.css" />
</head>
<body>
<div class="page-shell">
    <div class="login-card">
        <h1>Login</h1>
        <p>Use your student or advisor credentials.</p>
        <form action="login" method="post">
            <label>Email</label>
            <input type="email" name="email" required />
            <label>Password</label>
            <input type="password" name="password" required />
            <button type="submit">Sign In</button>
        </form>
        <div class="message error">
            <% if (request.getAttribute("error") != null) { %>
                <p><%= request.getAttribute("error") %></p>
            <% } %>
        </div>
        <div class="hint">
            <p>Sample users:</p>
            <p>Advisor: advisor@example.com / password</p>
            <p>Student: student1@example.com / password</p>
        </div>
    </div>
</div>
</body>
</html>
