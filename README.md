# Activity Point Management System

This simple PHP/MySQL project provides a student activity points portal and advisor approval dashboard.

## Features
- Student login and advisor login
- Student can add activity submissions with certificate upload
- System calculates points based on activity level and participation type
- Advisor can approve or reject pending submissions
- Student dashboard shows group-wise and total point progress
- Advisor dashboard shows a scrollable class summary table and student details
- Includes API routes with Bearer token authorization for integration

## Setup
1. Create a MySQL database and user.
2. Update `config.php` with your database credentials.
3. Run `schema.sql` in MySQL to create tables and sample users.
4. Place the project in your PHP web server root.
5. Ensure `uploads/` is writable by the web server.
6. Visit `index.php` and login with sample credentials:
   - Advisor: `advisor@example.com` / `password`
   - Student: `student1@example.com` / `password`

## API endpoints
- `POST /api/auth/login` - login returns token
- `GET/POST /api/activities` - get or add student activities
- `PUT /api/advisor/activities/{id}/approve` - approve/reject activity
- `GET /api/advisor/students` - list student scores

## Notes
- Total progress turns green once total points reach 120 and each group has at least 40.
- Group progress is shown in red until 40 points are reached.
